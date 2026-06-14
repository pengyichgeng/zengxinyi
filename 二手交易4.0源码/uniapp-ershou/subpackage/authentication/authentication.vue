<template>
	<view class="authentication pt24 pb24 container">
		<view class="step bf pb36 pl38 pr38 pt44 mb24">
			<view class="f26 c999 mb46" v-if="userInfo.remark&&userInfo.status != 1"><text
					style="color: red;">拒绝原因：</text>{{userInfo.remark}}</view>
			<view class="f26 c999 mb46">发布宝贝之前请先实名认证!</view>
			<u-steps :current="current" :dot="true">
				<u-steps-item title="实名认证">
					<view slot="icon" :class="['circle', 'flex', 'jc', 'alic', 'f26', { active_: current == 0 }]">1</view>
				</u-steps-item>
				<u-steps-item title="发布商品">
					<view slot="icon" :class="['circle', 'flex', 'jc', 'alic', 'f26', { active_: current == 1 }]">2</view>
				</u-steps-item>
				<u-steps-item title="绑定收款账号">
					<view slot="icon" :class="['circle', 'flex', 'jc', 'alic', 'f26', { active_: current == 2 }]">3</view>
				</u-steps-item>
			</u-steps>
		</view>
		<v-card title="证件图片" :header-border="false">
			<view class="grid_2">
				<view class="flex-c alic" style="border-radius: 12rpx;overflow: hidden;">
					<image :src="userInfo.idCardFront?userInfo.idCardFront:idcard_person" style="width: 308rpx;height: 238rpx;"
						mode="scaleToFill" v-if="" @click="uploadFilePromise(0)" />
					<!-- uploadFilePromise -->
					<!-- idCardFront: "", //身份证正面照片
					idCardVerso: "", //身份证反面照片 -->
					<view class="f24 c000 bt flex jc alic" style="width: 308rpx;height: 46rpx;">身份证正面</view>
				</view>
				<view class="flex-c alic" style="border-radius: 12rpx;overflow: hidden;">
					<image :src="userInfo.idCardVerso?userInfo.idCardVerso:idcard_person" style="width: 308rpx;height: 238rpx;"
						mode="scaleToFill" v-if="" @click="uploadFilePromise(1)" />
					<view class="f24 c000 bt flex jc alic" style="width: 308rpx;height: 46rpx;">身份证背面</view>
				</view>
			</view>
		</v-card>
		<v-card title="身份信息" :header-border="false">
			<u-form :model="userInfo" :rules="rules" ref="form" label-width="180rpx">
				<u-form-item label="姓名" prop="realName" :border-bottom="true">
					<u--input v-model="userInfo.realName" placeholder="请输入"></u--input>
				</u-form-item>
				<u-form-item label="身份证号" prop="idNumber" :border-bottom="false">
					<u--input v-model="userInfo.idNumber" placeholder="请输入"></u--input>
				</u-form-item>
			</u-form>
		</v-card>
		<v-button type="active" width="686rpx" height="100rpx" font-size="28rpx" v-if="userInfo.status != 1"
			@click="userCertification">{{btnStatus==1?'修改信息':'提交信息'}}</v-button>
		<u-popup :show="isShowTipXc" mode="top" :closeOnClickOverlay="true">
			<view class="tips">
				申请(获取相册)权限，便于您使用该功能用于平台账号认证
			</view>
		</u-popup>
		<u-popup :show="isShowTipXJ" mode="top" :closeOnClickOverlay="true">
			<view class="tips">
				申请(获取相机)权限，便于您使用该功能用于平台账号认证
			</view>
		</u-popup>
	</view>
</template>

<script>
	import configdata from '../../common/config.js';
	export default {
		data() {
			return {
				current: 0,
				idcard_person: 'https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/13/c4f08b716f9af5f878e7f93a3b15a516.png',
				idcard_national: 'https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/13/5caa861810b2e489478fec5f6b184a8a.png',
				model: {

				},
				rules: {
					realName: [{
							required: true,
							message: '请输入姓名',
							trigger: 'blur'
						},
						{
							pattern: /^[\u4E00-\u9FFF]+$/,
							message: '姓名格式不正确',
							trigger: 'blur'
						}
					],
					idNumber: [{
							required: true,
							message: '请输入身份证号',
							trigger: 'blur'
						},
						{
							// pattern: /(^\\d{15}$)|(^\\d{18}$)|(^\\d{17}(\\d|X|x)$)/,
							pattern: /^[1-9]\d{5}(18|19|20)\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/,
							message: '身份证号格式不正确',
							trigger: 'blur'
						}
					]
				},
				userInfo: {
					idCardFront: "", //身份证正面照片
					idCardVerso: "", //身份证反面照片
					realName: "", //真实姓名
					idNumber: "", //证件号码
					id: '',
					remark: ''
				},
				btnStatus: 0,
				isShowTipXc: false,
				taskid: '',
				isShowTipXJ: false
			}
		},
		onReady() {
			this.$refs.form.setRules(this.rules)
		},
		onLoad(option) {
			if (option.taskid) {
				this.taskid = option.taskid
			}
			this.getUserCertification()
		},
		methods: {
			close() {
				this.isShowTips = false
			},
			confirmBtn() {
				let that = this;
				that.isShowTips = false

			},
			getImage() {},
			// 获取实名认证详情
			getUserCertification() {
				this.$Request.getT('/app/userCertification/getUserCertificationByUserId?userId=' + uni.getStorageSync('userId'))
					.then(res => {
						if (res.code == 0) {
							if (res.data) {
								this.userInfo = res.data
								if (this.userInfo.idCardFront && this.userInfo.idCardVerso && this.userInfo.realName && this.userInfo
									.idNumber) {
									this.btnStatus = 1
								}
							}
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
			uploadFilePromise(phoneType) {
				let that = this;
				that.phoneType = phoneType
				// #ifdef APP
				uni.showActionSheet({
					itemList: ['拍摄', '从相册选择'],
					success(res) {
						if (res.tapIndex === 0) {
							// 首先检查是否已经有权限
							console.log('11111111111')
							// 在弹出选择弹框之前先判断一下是否获取了相册权限
							const sysInfo = uni.getSystemInfoSync()
							if (sysInfo.osName == 'ios') { //ios

							} else { //安卓
								console.log('走这里了')
								var Manifest = plus.android.importClass("android.Manifest");
								var MainActivity = plus.android.runtimeMainActivity();
								let flag = MainActivity.checkSelfPermission(Manifest.permission
									.CAMERA)
								console.log(flag); // 查看是否拥有相机权限 -1/0
								if (flag == -1) { //没有授权
									that.isShowTipXJ = true
									plus.android.requestPermissions(['android.permission.CAMERA'], (
										success) => {
										if (success.deniedAlways && success.deniedAlways.length > 0) {
											that.isShowTipXJ = true
											uni.showModal({
												title: '获取您的相机信息',
												content: '您是否允许转卖申请(获取相机)权限，便于您使用该功能用于平台账号认证',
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
													that.isShowTipXJ = false
												}
											});

										} else {
											that.isShowTipXJ = false
										}
									}, (err) => {
										console.log(err)
										that.isShowTipXJ = false
									})
									return
								} else {
									that.isShowTipXJ = false
								}
							}
							that.isShowTipXJ = false
							// 用户选择了拍照
							uni.chooseImage({
								count: 2,
								sourceType: ['camera'], // 指定仅拍照
								success(res) {
									console.log('拍照:', res.tempFilePaths);
									for (let i = 0; i < 1; i++) {
										that.$queue.showLoading("上传中...");
										uni.uploadFile({ // 上传接口
											url: that.config("APIHOSTA") + '/alioss/upload',
											filePath: res.tempFilePaths[i],
											name: 'file',
											success: (uploadFileRes) => {
												let url = JSON.parse(uploadFileRes.data).data
												that.phoneType == 0 ? that.userInfo.idCardFront = url : that.userInfo.idCardVerso =
													url
												console.log(that.userInfo.idCardFront, "正面")
												console.log(that.userInfo.idCardVerso, "返面")
												uni.hideLoading();
											}
										});
									}
								}
							});
						} else if (res.tapIndex === 1) {
							// 首先检查是否已经有权限
							console.log('11111111111')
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
												title: '获取您的相册信息',
												content: '您是否允许转卖申请(获取相册)权限，便于您使用该功能用于平台账号认证',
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
							// 用户选择了从相册选择
							uni.chooseImage({
								count: 2,
								sourceType: ['album'], // 指定仅从相册选择
								success(res) {
									console.log('从相册选择:', res.tempFilePaths);
									for (let i = 0; i < 1; i++) {
										that.$queue.showLoading("上传中...");
										uni.uploadFile({ // 上传接口
											url: that.config("APIHOSTA") + '/alioss/upload',
											filePath: res.tempFilePaths[i],
											name: 'file',
											success: (uploadFileRes) => {
												let url = JSON.parse(uploadFileRes.data).data
												that.phoneType == 0 ? that.userInfo.idCardFront = url : that.userInfo.idCardVerso =
													url
												console.log(that.userInfo.idCardFront, "正面")
												console.log(that.userInfo.idCardVerso, "返面")
												uni.hideLoading();
											}
										});
									}
								}
							});
						}
					}
				});
				// #endif
				// #ifndef APP
				console.log('2222222222222')
				uni.chooseImage({
					count: 3,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < 1; i++) {
							that.$queue.showLoading("上传中...");
							uni.uploadFile({ // 上传接口
								// url: 'http://192.168.0.129:8081/alioss/upload', //真实的接口地址
								url: that.config("APIHOSTA") + '/alioss/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									let url = JSON.parse(uploadFileRes.data).data
									that.phoneType == 0 ? that.userInfo.idCardFront = url : that.userInfo.idCardVerso = url
									console.log(that.userInfo.idCardFront, "正面")
									console.log(that.userInfo.idCardVerso, "返面")
									uni.hideLoading();
								}
							});
						}
					}
				})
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
				let data = {
					userId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/user/selectUserByUserId', data).then(res => {
					if (res.code == 0) {
						uni.setStorageSync('status1', res.data.status1)
						uni.setStorageSync('isAuth', res.data.isAuth)
					} else {
						this.userInfo = {}
					}
				})
			},
			// 添加实名认证信息
			userCertification() {
				if (!this.userInfo.idCardFront) {
					uni.showToast({
						title: '请上传身份证正面',
						icon: 'none'
					})
					return
				}
				if (!this.userInfo.idCardVerso) {
					uni.showToast({
						title: '请上传身份证反面',
						icon: 'none'
					})
					return
				}
				if (!this.userInfo.realName) {
					uni.showToast({
						title: '请输入真实姓名',
						icon: 'none'
					})
					return
				}
				if (!this.userInfo.idNumber) {
					uni.showToast({
						title: '请输入证件号码',
						icon: 'none'
					})
					return
				}
				let data = {
					userId: uni.getStorageSync('userId'),
					idCardFront: this.userInfo.idCardFront, //身份证正面照片
					idCardVerso: this.userInfo.idCardVerso, //身份证反面照片
					realName: this.userInfo.realName, //真实姓名
					idNumber: this.userInfo.idNumber, //证件号码
					id: this.userInfo.id,
					taskId: this.taskid
				}
				this.$Request.postT('/app/userCertification/saveUserCertification', data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '实名认证信息提交成功，请等待审核',
							icon: 'none'
						})
						setTimeout(() => {
							uni.navigateBack()
							this.getUserInfo()
							uni.removeStorageSync('taskid')
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			}
		}
	}
</script>


<style lang="scss" scoped>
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

	.circle {
		width: 34rpx;
		height: 34rpx;
		border-radius: 50%;
		background: #999;
		color: #fff;
	}

	.active_ {
		background: #27AE60 !important;
		color: #000 !important;
	}

	.grid_2 {
		// @include grid-layout(2, 16rpx);
		display: grid;
		grid-template-columns: repeat(2, 1fr);
		grid-column-gap: 16rpx;
		grid-row-gap: 0;
		// grid-layout($col, $colGap, $rowGap: 0rpx)
		// @include grid-layout(3, 40rpx, 40rpx);
	}

	::v-deep .u-text__value {
		font-size: 24rpx;
		font-weight: bold;
	}

	::v-deep .u-input {
		border: none !important;
	}

	::v-deep .card_content {
		padding-top: 0 !important;
	}

	::v-deep .u-form-item {
		padding-left: 10rpx;

		&:first-child {
			.u-form-item__body {
				padding-top: 0 !important;
			}
		}
	}


	::v-deep .btn {
		margin: 0 auto;
	}
</style>