<template>
	<view class="container">
		<v-navbar back-text="拍照上传" bg-color="#fff"></v-navbar>

		<view class="camera_content">
			<!-- 宝藏名称 -->
			<view class="treasure_title flex jc alic">
				<text class="f30 bold c333">{{ productName || '神秘宝藏' }}</text>
			</view>

			<!-- 模式切换 -->
			<view class="mode_tabs flex jc alic">
				<view class="mode_tab" :class="{ active: mode === 'standard' }" @click="switchMode('standard')">
					<text class="f26">标准模式</text>
				</view>
				<view class="mode_tab" :class="{ active: mode === 'lazy' }" @click="switchMode('lazy')">
					<text class="f26">懒人模式</text>
				</view>
			</view>

			<!-- 标准模式 -->
			<view class="photo_grid" v-if="mode === 'standard'">
				<view class="photo_item" v-for="(item, index) in standardPhotos" :key="index" @click="takePhoto(index)">
					<view class="photo_box flex-c alic jc" v-if="!item.path">
						<u-icon name="camera" color="#ccc" size="48"></u-icon>
						<text class="f24 c999 mt16">{{ item.label }}</text>
					</view>
					<view class="photo_preview" v-else @click.stop="takePhoto(index)">
						<image :src="item.path" mode="aspectFill" class="photo_img"></image>
						<view class="photo_retake flex alic jc">
							<u-icon name="reload" color="#fff" size="20"></u-icon>
							<text class="f22" style="color:#fff;">重拍</text>
						</view>
					</view>
				</view>
			</view>

			<!-- 懒人模式 -->
			<view class="photo_grid" v-if="mode === 'lazy'">
				<view class="photo_item photo_item_lazy" @click="takePhoto(0)">
					<view class="photo_box flex-c alic jc" v-if="!lazyPhoto.path">
						<u-icon name="camera" color="#ccc" size="48"></u-icon>
						<text class="f24 c999 mt16">拍小票</text>
					</view>
					<view class="photo_preview" v-else @click.stop="takePhoto(0)">
						<image :src="lazyPhoto.path" mode="aspectFill" class="photo_img"></image>
						<view class="photo_retake flex alic jc">
							<u-icon name="reload" color="#fff" size="20"></u-icon>
							<text class="f22" style="color:#fff;">重拍</text>
						</view>
					</view>
				</view>
			</view>

			<!-- 压缩提示 -->
			<view class="compress_tip flex jc alic" v-if="uploading">
				<text class="f24 c999">正在处理图片，请稍候...</text>
			</view>
			<view class="compress_tip flex jc alic" v-else-if="uploadDone">
				<text class="f24 c999" style="color:#27AE60;">图片上传完成 ✓</text>
			</view>
			<view class="compress_tip flex jc alic" v-else-if="compressDone && !uploading && !uploadDone">
				<text class="f24 c999">图片压缩完成，点击提交上传</text>
			</view>

			<!-- 上传进度条 -->
			<view class="progress_section" v-if="uploading">
				<view class="progress_bar">
					<view class="progress_fill" :style="{ width: progress + '%' }"></view>
				</view>
				<text class="f24 c999 mt16">上传进度 {{ progress }}%</text>
			</view>

			<!-- 提交按钮 -->
			<view class="btn_section">
				<view class="submit_btn flex jc alic" @click="submitPhotos">
					<text class="f32 bold" style="color: #fff;">提交寻宝</text>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	import configdata from '../../common/config.js'

	export default {
		data() {
			return {
				productName: '',
				treasureId: '',
				mode: 'standard',
				standardPhotos: [
					{ label: '超市门面', path: '', key: 'shopImage' },
					{ label: '商品实物', path: '', key: 'productImage' },
					{ label: '价格标签', path: '', key: 'priceImage' }
				],
				lazyPhoto: { path: '', key: 'receiptImage' },
				progress: 0,
				uploading: false,
				uploadDone: false,
				uploadedUrls: {}
			}
		},
		onLoad(options) {
			if (options.treasureId) {
				this.treasureId = options.treasureId
			}
			if (options.productName) {
				this.productName = decodeURIComponent(options.productName)
			}
		},
		methods: {
			switchMode(mode) {
				this.mode = mode
				this.uploadDone = false
				this.uploadedUrls = {}
				this.progress = 0
			},
			takePhoto(index) {
				if (!uni.getStorageSync('token')) {
					uni.navigateTo({ url: '/pages/public/login' })
					return
				}
				let that = this
				uni.chooseImage({
					count: 1,
					sourceType: ['camera'],
					success: function(res) {
						let path = res.tempFilePaths[0]
						// 压缩图片
						uni.compressImage({
							src: path,
							quality: 80,
							success: function(compressRes) {
								let compressedPath = compressRes.tempFilePath || path
								if (that.mode === 'standard') {
									that.standardPhotos[index].path = compressedPath
									that.$forceUpdate()
								} else {
									that.lazyPhoto.path = compressedPath
									that.$forceUpdate()
								}
							},
							fail: function() {
								if (that.mode === 'standard') {
									that.standardPhotos[index].path = path
								} else {
									that.lazyPhoto.path = path
								}
							}
						})
					}
				})
			},
			async submitPhotos() {
				if (!uni.getStorageSync('token')) {
					uni.navigateTo({ url: '/pages/public/login' })
					return
				}
				let that = this

				// 检查是否已拍照
				if (this.mode === 'standard') {
					let hasPhoto = this.standardPhotos.some(p => p.path)
					if (!hasPhoto) {
						uni.showToast({ title: '请至少拍摄一张照片', icon: 'none' })
						return
					}
				} else {
					if (!this.lazyPhoto.path) {
						uni.showToast({ title: '请拍摄小票照片', icon: 'none' })
						return
					}
				}

				that.uploading = true
				that.progress = 0

				// 收集需要上传的照片
				let uploadTasks = []
				if (this.mode === 'standard') {
					this.standardPhotos.forEach((photo, index) => {
						if (photo.path) {
							uploadTasks.push({ path: photo.path, key: photo.key })
						}
					})
				} else {
					uploadTasks.push({ path: this.lazyPhoto.path, key: this.lazyPhoto.key })
				}

				let total = uploadTasks.length
				let completed = 0
				let submitData = { treasureId: this.treasureId, submitType: this.mode === 'standard' ? '1' : '2' }

				// 依次上传每张照片
				for (let task of uploadTasks) {
					try {
						await new Promise((resolve, reject) => {
							uni.uploadFile({
								url: configdata.APIHOSTA + '/alioss/upload',
								filePath: task.path,
								name: 'file',
								header: {
									'token': uni.getStorageSync('token')
								},
								success: function(res) {
									let data = JSON.parse(res.data)
									if (data.code == 0) {
										submitData[task.key] = data.data || data.url || data
										completed++
										that.progress = Math.floor((completed / total) * 90)
										resolve()
									} else {
										uni.showToast({ title: '上传失败', icon: 'none' })
										that.uploading = false
										reject(new Error('上传失败'))
									}
								},
								fail: function(err) {
									uni.showToast({ title: '上传失败', icon: 'none' })
									that.uploading = false
									reject(err)
								}
							})
						})
					} catch (e) {
						console.error('照片上传异常', e)
						that.uploading = false
						return
					}
				}

				that.progress = 90
				// 所有图片上传完成后提交
				this.$Request.postT('/app/funMarket/submitTreasure', submitData).then(res => {
					that.progress = 100
					that.uploading = false
					that.uploadDone = true
					if (res.code == 0) {
						uni.showToast({ title: '提交成功', icon: 'success' })
						setTimeout(() => {
							uni.redirectTo({
								url: '/pages/dynamic/funmarket-result'
							})
						}, 1000)
					} else {
						uni.showToast({ title: res.msg, icon: 'none' })
					}
				}).catch(() => {
					that.uploading = false
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	.container {
		background: #f5f5f5;
		min-height: 100vh;
	}

	.camera_content {
		padding: 24rpx 24rpx 140rpx;
	}

	.treasure_title {
		background: #fff;
		border-radius: 16rpx;
		padding: 24rpx;
		margin-bottom: 20rpx;
	}

	.mode_tabs {
		background: #F0F0F0;
		border-radius: 40rpx;
		padding: 6rpx;
		margin-bottom: 24rpx;
	}

	.mode_tab {
		flex: 1;
		text-align: center;
		padding: 14rpx 0;
		border-radius: 36rpx;
		color: #999;

		&.active {
			background: #fff;
			color: #27AE60;
			font-weight: bold;
			box-shadow: 0 2rpx 8rpx rgba(0, 0, 0, 0.08);
		}
	}

	.photo_grid {
		display: flex;
		flex-wrap: wrap;
		justify-content: space-between;
	}

	.photo_item {
		width: calc(50% - 12rpx);
		margin-bottom: 24rpx;

		&.photo_item_lazy {
			width: 100%;
		}
	}

	.photo_box {
		width: 100%;
		height: 320rpx;
		background: #fff;
		border-radius: 16rpx;
		border: 2rpx dashed #ddd;
	}

	.photo_preview {
		width: 100%;
		height: 320rpx;
		border-radius: 16rpx;
		overflow: hidden;
		position: relative;
	}

	.photo_img {
		width: 100%;
		height: 100%;
	}

	.photo_retake {
		position: absolute;
		top: 0;
		right: 0;
		background: rgba(0, 0, 0, 0.5);
		border-radius: 0 0 0 16rpx;
		padding: 8rpx 16rpx;
	}

	.compress_tip {
		padding: 20rpx 0;
	}

	.progress_section {
		text-align: center;
		padding: 20rpx 0;
	}

	.progress_bar {
		width: 100%;
		height: 12rpx;
		background: #E8E8E8;
		border-radius: 6rpx;
		overflow: hidden;
	}

	.progress_fill {
		height: 100%;
		background: linear-gradient(90deg, #27AE60, #2ECC71);
		border-radius: 6rpx;
		transition: width 0.3s ease;
	}

	.btn_section {
		margin-top: 30rpx;
	}

	.submit_btn {
		width: 100%;
		height: 88rpx;
		background: linear-gradient(135deg, #27AE60, #2ECC71);
		border-radius: 44rpx;
	}
</style>
