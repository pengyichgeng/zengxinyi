<template>
	<view>
		<view class="">
			<view class="usermain-item ">
				<view>头像</view>
				<view>
					<image :src="avatar || '/static/logo.png'" v-if="avatar==null" mode=""
						style="width: 111rpx;height: 111rpx;border-radius: 50%;" @click="uploadImg()"></image>
					<!-- #ifdef MP-WEIXIN -->
					<button v-else open-type="chooseAvatar" @chooseavatar="onChooseAvatar">
						<image style="width: 100rpx;height: 100rpx;border-radius: 50%" :src="avatar"></image>
					</button>
					<!-- #endif -->
					<!-- #ifndef MP-WEIXIN -->
					<image v-else :src="avatar" style="width: 100rpx;height: 100rpx;border-radius: 100rpx;" @click="uploadImg()">
					</image>
					<!-- #endif -->
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>用户名</view>
				<view>
					<view class="cu-form-group">
						<input type="nickname" v-model="userName" placeholder="请输入用户名" />
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>手机号码</view>
				<view>
					<view class="cu-form-group">
						<input v-model="phone" :disabled="true" />
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>简介</view>
				<view>
					<view class="cu-form-group">
						<input v-model="synopsis" />
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>年龄</view>
				<view>
					<view class="cu-form-group">
						<input v-model="age" />
					</view>
				</view>
			</view>
		</view>
		<view class="footer-btn">
			<view class="usermain-btn" @click="messagebtn()">保存</view>
		</view>
		<u-popup :show="isShowTipXc" mode="top" :closeOnClickOverlay="true">
			<view class="tips">
				申请相册(相机)权限，便于您使用该功能上传您的照片/图片/视频及用于更换头像、与客服沟通、保存图片等场景中读取和写入相册和文件内容
			</view>
		</u-popup>
	</view>
</template>

<script>
	import configdata from '../../common/config.js';
	export default {
		data() {
			return {
				isShowTipXc: false,
				avatar: '/static/logo.png',
				userName: '',
				nickName: '',
				userId: '',
				realName: '',
				weChatId: "",
				password: '',
				platform: '',
				createTime: '',
				money: '',
				jiFen: '',
				status: '',
				zhiFuBao: '',
				zhiFuBaoName: '',
				age: 0,
				synopsis: '用一句话介绍自己~',
				phone: ''
			};
		},
		onLoad(e) {
			this.getUserInfo()
		},
		methods: {
			//微信填写能力获取头像
			onChooseAvatar(e) {
				console.log(e.detail.avatarUrl)
				let that = this;
				let token = uni.getStorageSync('token');
				uni.showLoading({
					title: '上传中...'
				});
				uni.uploadFile({
					// url: config.APIHOST1 + '/alioss/upload', //仅为示例，非真实的接口地址
					url: that.config("APIHOSTA") + '/alioss/upload', //仅为示例，非真实的接口地址
					filePath: e.detail.avatarUrl,
					// filePath: res.tempFilePaths[0],
					header: {
						token: token
					},
					name: 'file',
					success: uploadFileRes => {
						let url = JSON.parse(uploadFileRes.data).data;
						that.$Request.postJson(
							'/app/user/updateUserImageUrl?avatar=' + url).then(
							res => {
								uni.hideLoading();
								if (res.code === 0) {
									that.$queue.showToast(
										"更新成功");
									that.getUserInfo();
								}
							});
					}
				});

			},
			// goMyAddress() {
			// 	uni.navigateTo({
			// 		url: '../jifen/myaddress'
			// 	});
			// },
			uploadImg() {
				let that = this
				// #ifdef APP
				// 在弹出选择弹框之前先判断一下是否获取了相册权限
				const sysInfo = uni.getSystemInfoSync()
				if (sysInfo.osName == 'ios') { //ios

				} else { //安卓
					console.log('走这里了')
					var Manifest = plus.android.importClass("android.Manifest");
					var MainActivity = plus.android.runtimeMainActivity();
					let flag = MainActivity.checkSelfPermission(Manifest.permission
						.READ_EXTERNAL_STORAGE)
					console.log(flag); // 查看是否拥有相机权限 -1/0
					if (flag == -1) { //没有授权
						that.isShowTipXc = true
						plus.android.requestPermissions(['android.permission.READ_EXTERNAL_STORAGE'], (
							success) => {
							if (success.deniedAlways && success.deniedAlways.length > 0) {
								that.isShowTipXc = true
								uni.showModal({
									title: '获取您的相册/相机信息',
									content: '您是否允许申请(获取相册/相机)权限，便于您使用该功能用于上传您的照片/图片/视频及用于更换头像、与客服沟通、保存图片等场景中读取和写入相册和文件内容',
									success: function(res) {
										if (res.confirm) {
											uni.openAppAuthorizeSetting({
												success(res) {
													console.log(res)
												}
											})
										} else if (res.cancel) {
											// console.log('用户点击取消');
										}
										that.isShowTipXc = false
									}
								});

							} else {
								that.isShowTipXc = false
							}
						}, (err) => {
							console.log(err)
							that.isShowTipXc = false
						})
						return
					} else {
						that.isShowTipXc = false
					}
				}
				that.isShowTipXc = false
				uni.chooseImage({
					count: 1, //默认9
					sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
					sourceType: ['album'], //从相册选择
					success: function(res) {
						uni.showLoading({
							title: '上传中...'
						});
						let token = uni.getStorageSync('token');
						let userId = uni.getStorageSync('userId');
						uni.uploadFile({
							// url: that.config("APIHOST1") +'/alioss/upload', //真实的接口地址
							url: that.config("APIHOSTA") + '/alioss/upload', //真实的接口地址
							filePath: res.tempFilePaths[0],
							header: {
								token: token
							},
							name: 'file',
							success: uploadFileRes => {
								let url = JSON.parse(uploadFileRes.data);
								console.log(url.data, "urlurl")
								that.avatar = url.data
								uni.hideLoading();
							}
						});
					}
				});
				// #endif
				// #ifndef APP
				uni.chooseImage({
					count: 1, //默认9
					sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
					sourceType: ['album'], //从相册选择
					success: function(res) {
						uni.showLoading({
							title: '上传中...'
						});
						let token = uni.getStorageSync('token');
						let userId = uni.getStorageSync('userId');
						uni.uploadFile({
							// url: that.config("APIHOST1") +'/alioss/upload', //真实的接口地址
							url: that.config("APIHOSTA") + '/alioss/upload', //真实的接口地址
							filePath: res.tempFilePaths[0],
							header: {
								token: token
							},
							name: 'file',
							success: uploadFileRes => {
								let url = JSON.parse(uploadFileRes.data);
								console.log(url.data, "urlurl")
								that.avatar = url.data
								uni.hideLoading();
							}
						});
					}
				});
				// #endif

			},
			config: function(name) {
				var info = null;
				if (name) {
					var name2 = name.split("."); //字符分割
					if (name2.length > 1) {
						info = configdata[name2[0]][name2[1]] || null;
					} else {
						info = configdata[name] || null;
					}
					if (info == null) {
						let web_config = cache.get("web_config");
						if (web_config) {
							if (name2.length > 1) {
								info = web_config[name2[0]][name2[1]] || null;
							} else {
								info = web_config[name] || null;
							}
						}
					}
				}
				return info;
			},
			getUserInfo() {
				let userId = uni.getStorageSync('userId')
				this.$Request.getT("/app/user/selectUserByUserId?userId=" + userId).then(res => {
					if (res.code == 0) {
						this.$queue.setData('avatar', res.data.avatar);
						this.$queue.setData('userId', res.data.userId);
						this.$queue.setData('userName', res.data.userName);
						this.$queue.setData('age', res.data.age);
						this.age = res.data.age ? res.data.age : 0;
						this.avatar = res.data.avatar;
						this.userName = res.data.userName;
						this.phone = res.data.phone;
						if (res.data.profile != '' && res.data.profile != null) {
							this.synopsis = res.data.profile
						} else {
							this.synopsis = '用一句话介绍自己~'
						}
					}
					uni.hideLoading();
				});
			},
			// 保存
			messagebtn() {
				if (!this.userName) {
					uni.showToast({
						title: "用户名不能为空",
						icon: "none"
					})
				} else if (!this.synopsis) {
					uni.showToast({
						title: "个人简介不能为空",
						icon: "none"
					})
				} else {
					uni.showModal({
						title: '温馨提示',
						content: '确定保存信息',
						success: e => {
							if (e.confirm) {
								this.$Request.postJson("/app/user/updateUser", {
									userId: uni.getStorageSync('userId'),
									userName: this.userName,
									avatar: this.avatar,
									age: this.age,
									profile: this.synopsis
								}).then(res => {
									if (res.code === 0) {
										uni.showToast({
											title: '保存成功',
											icon: "none"
										})
										setTimeout(function() {
											uni.navigateBack()
										}, 1000)
									} else {
										uni.showToast({
											title: res.msg,
											icon: "none"
										})
									}
								})
							}
						}
					});
				}
			}
		},
		// userphone(){
		// 	uni.navigateTo({
		// 		url:'/pages/my/userphone'
		// 	})
		// }

	};
</script>

<style>
	page {
		/* background: #1c1b20; */
		background: #FFFFFF;
	}

	.tips {
		width: 100%;
		padding: 30rpx;
		font-size: 26rpx;
		color: #333333;
		position: fixed;
		top: 0rpx;
		left: 0;
		z-index: 99999 !important;
		background-color: #ffffff;
	}

	button::after {
		border: none;
		background-color: none;
	}

	button {
		position: relative;
		display: block;
		margin-left: auto;
		margin-right: auto;
		padding-left: 0px;
		padding-right: 0px;
		box-sizing: border-box;
		text-decoration: none;
		/* line-height: 1.35; */
		overflow: hidden;
		color: #666666;
		/* background-color: #fff; */
		background-color: rgba(255, 255, 255, 0) !important;
		width: 100%;
		height: 100%;
		/* margin-top: 90rpx; */

	}


	.usermain-item {
		display: flex;
		align-items: center;
		margin: 0 40rpx;
		padding: 10rpx 0;
		justify-content: space-between;
		border-bottom: 1rpx solid #e5e5e5;
		/* border-bottom: 2rpx solid #f2f2f2; */
	}

	.usermain-item.item-padding {
		/* padding: 0; */
	}

	.cu-form-group {
		padding: 0;
		background: #ffffff;
		text-align: right;
	}

	.cu-form-group input {
		background: #ffffff;
		font-size: 28rpx;
		/* color: #fff; */

	}

	.footer-btn {
		margin-top: 150rpx;
	}

	.footer-btn .usermain-btn {
		color: #FFFFFF;
		background: #FFE60F;
		text-align: center;
		width: 450rpx;
		height: 80rpx;
		font-size: 28rpx;
		line-height: 80rpx;
		margin: 0 auto;
		border-radius: 40rpx;
	}
</style>