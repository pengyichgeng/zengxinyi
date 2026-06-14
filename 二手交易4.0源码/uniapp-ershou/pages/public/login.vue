<template>
	<view class="container">
		<view class="bulebg"></view>
		<view @click="navBack()">
			<image src="../../static/zf/back.png" class="bg-back"
				:style="{ top: searchBarTop + searchBarHeight - 20 + 'px' }"></image>
		</view>
		<!-- #ifndef MP-WEIXIN -->
		<view class="register">
			<view class="back-btn yticon icon-zuojiantou-up" @click="navBack"></view>
			<view :style="isopen ? 'padding-top: 200rpx;' : 'padding-top: 200rpx;'" class=""
				style="margin-left: 50rpx;color: #333333;font-size: 42upx;font-weight: 500;">
				<view style="margin-top: 20upx;">手机登录</view>
				<!-- <view class="" v-if="shows == true">
					youmesdfsadfasdf
				</view> -->
				<view class="text-sm margin-top-xs" style="color: #999999;">未注册的手机号将自动创建账号</view>
			</view>
			<view style="margin:104rpx 50rpx 0;">
				<wInput v-model="phoneData" type="number" maxlength="11" placeholder="请输入手机号" isShowCode ref="runCode"
					@setCode="sendMsg()"></wInput>
				<!-- <wInput v-model="passData" type="number" maxlength="6" placeholder="请输入密码"></wInput> -->
				<wInput v-model="verCode" type="number" maxlength="6" placeholder="请输入手机验证码" :isReturn="true"
					@toLogin="startReg">
				</wInput>
				<wInput v-show="show" v-model="invitation" ref="setNumberCode" placeholder="请填写邀请码(选填)"></wInput>
			</view>
			<view class="flex justify-between" style="margin: 0 50rpx;">
				<view class="" style="color: #999999;font-size: 26rpx;" @click="bingwx()" v-if="isopen"> 微信快捷登录</view>
				<view class="" style="color: #999999;font-size: 26rpx;" @click="navigate('/pages/public/loginphone')">
					账号密码登录
				</view>
				<view class="" style="color: #999999;font-size: 26rpx;" @click="gozhuce()"> 快速注册</view>
			</view>

			<wButton text="登 录" :rotate="isRotate" @click.native="startReg()"></wButton>

			<view class="footer">
				<u-checkbox-group placement="column" @change="checkboxChange">
					<u-checkbox shape="circle" :customStyle="{marginBottom: '1px'}" size="13" v-model="checkboxValue1"
						activeColor="#ffe60f" :name="label">
					</u-checkbox>
				</u-checkbox-group>
				<text style="margin-left: 10upx;">已阅读并同意</text>
				<navigator url="/mine/setting/mimi" open-type="navigate"><text style="color: #ffe60f;">《隐私政策》</text>及
				</navigator>
				<navigator url="/mine/setting/xieyi?type=177" open-type="navigate"><text style="color: #ffe60f;">《注册协议》</text>
				</navigator>
			</view>
		</view>
		<!-- #endif -->
		<!-- 小程序状态下登录 -->
		<!-- #ifdef MP-WEIXIN -->
		<view class="mp_wxBox">
			<view>
				<view class="headers">
					<image src="../../static/logo.png" style="border-radius: 50%;"></image>
				</view>
				<view class="content">
					<view>申请获取以下权限</view>
					<text>获得你的公开信息(昵称，头像、地区等)</text>
				</view>

				<button v-if="weixinPhone" style="background: #ffe60f;color: #333333;" class="bottom" open-type="getPhoneNumber"
					@getphonenumber="getPhoneNumber">
					授权手机号
				</button>
				<button v-else style="background: #ffe60f;color: #333333;" class='bottom' bindtap="getUserProfile"
					@click="wxGetUserInfo">
					授权登录
				</button>
			</view>
		</view>
		<view>
			<view class="footer_weixin">
				<u-checkbox-group placement="column" @change="checkboxChange">
					<u-checkbox shape="circle" :customStyle="{marginBottom: '1px'}" size="13" v-model="checkboxValue1"
						activeColor="#ffe60f" :name="label">
					</u-checkbox>
				</u-checkbox-group>
				<text style="margin-left: 10upx;margin-right: 0;">同意</text>
				<navigator url="/mine/setting/mimi" open-type="navigate">《隐私政策》</navigator>和
				<navigator url="/mine/setting/xieyi?type=515" open-type="navigate">《用户协议》</navigator>
			</view>
		</view>
		<!-- #endif -->

	</view>
</template>
<script>
	import wInput from '@/components/watch-login/watch-input.vue' //input
	import wButton from '@/components/watch-login/watch-button.vue' //button
	export default {
		components: {
			wInput,
			wButton,
		},
		data() {
			return {
				shows: false,
				mobile: '',
				code: '',
				weixinLogin: false,
				sending: false,
				sendTime: '获取验证码',
				count: 60,
				weixinPhone: false,
				sendDataList: {},
				sessionkey: '',
				phoneNum: false,

				phoneData: '',
				verCode: '',
				invitation: '',
				show: '',
				showAgree: false, //协议是否选择
				isRotate: false, //是否加载旋转
				platform: "H5",
				sysphone: '1',
				isopen: false,
				searchBarTop: 60, //搜索栏的外边框高度，单位px
				searchBarHeight: 0, //搜索栏的高度，单位px
				goodData: {}, //商品信息
				avatar: 'https://tcxxgj.xianmaxiong.com/file/uploadPath/2024/10/22/55b5afaacb619fdec242f9b50cf25aeb.png',
				inviterInviterCode: '', //邀请人的邀请码
				postData: {},
				checkboxValue1: ['1'],
				// 基本案列数据
				checkboxList1: [{
					name: '2'
				}],
				label: false
			};
		},
		onLoad(e) {
			if (e.invitationCode) {
				// 邀请人的邀请码
				this.inviterInviterCode = e.invitationCode
				this.invitation = this.inviterInviterCode
			} else {
				if (uni.getStorageSync('invitationCode')) {
					this.inviterInviterCode = uni.getStorageSync('invitationCode')
					this.invitation = this.inviterInviterCode
					console.log('11111')
				} else {
					let yhq = '';
					this.$Request.getT('/app/common/type/509').then(res => {
						if (res.code == 0) {
							yhq = res.data.value
						}
					});
					setTimeout(() => {
						this.inviterInviterCode = yhq
						this.invitation = this.inviterInviterCode
					}, 500)
				}
			}






			console.log(e, "e.inviterCodee.inviterCodee.inviterCode")
			// #ifdef APP-PLUS
			this.platform = 'app'
			//#endif
			//#ifdef H5
			this.platform = 'H5'
			// #endif 
			// #ifdef APP
			if (plus.os.name.toLowerCase() === 'android') {
				this.sysphone = 1;
			} else {
				this.sysphone = 2;
			}
			// #endif
			// #ifdef H5
			let ua = navigator.userAgent.toLowerCase();
			if (ua.indexOf('micromessenger') !== -1) {
				//公众号是否自动登录  297
				this.$Request.get(`/app/common/type/` + 108).then(res => {
					if (res.code == 0) {
						if (res.data && res.data.value && res.data.value == '是') {
							this.isopen = true;
						} else {
							this.isopen = false;
						}
					}
				})
			} else {
				this.isopen = false;
			}
			// #endif
			// #ifdef H5
			this.selbindwx()
			// #endif

			// #ifdef MP-WEIXIN
			let topHeight = uni.getSystemInfoSync().statusBarHeight
			let menuButtonInfo = uni.getMenuButtonBoundingClientRect();
			this.searchBarTop = topHeight;
			this.searchBarHeight = menuButtonInfo.height;
			// #endif

		},
		methods: {
			checkboxChange(e) {
				if (e.length <= 0) {
					this.showAgree = false
				} else {
					this.showAgree = true
				}
				console.log(this.showAgree, "this.showAgree")
			},
			// 跳转注册
			gozhuce() {

				uni.navigateTo({
					url: '/pages/public/register'
				})
			},
			// 返回
			navBack() {
				// uni.navigateBack()
				uni.switchTab({
					url: '/pages/index/index'
				})
			},
			selbindwx() {
				let ua = navigator.userAgent.toLowerCase();
				if (ua.indexOf('micromessenger') !== -1) {
					let openid = uni.getStorageSync('openid');
					let userId = uni.getStorageSync('userId');
					// let that = this;
					if (window.location.href.indexOf('?code=') !== -1 || window.location.href.indexOf('&code=') !==
						-1) {
						let code;
						if (window.location.href.indexOf('?code=') !== -1) {
							code = window.location.href.split('?code=')[1].split('&')[0];
						} else {
							code = window.location.href.split('&code=')[1].split('&')[0];
						}
						let data = {
							code: code
						}
						this.$Request.getT('/app/Login/getOpenId', data).then(ret => {
							if (ret.code == 0) {
								uni.setStorageSync('openid', ret.data)
								this.$Request.getT('/app/Login/openid/login', {
									openId: ret.data
								}).then(res => {
									if (res.code == 0) {
										uni.setStorageSync("phone", res.user.phone);
										uni.setStorageSync("userId", res.user.userId);
										uni.setStorageSync("token", res.token);
										uni.setStorageSync('sex', res.user.sex)
										uni.setStorageSync('openId', res.user.openId)
										uni.setStorageSync("userName", res.user.userName);
										uni.setStorageSync("avatar", res.user.avatar);
										uni.setStorageSync("invitation", res.user.invitationCode);
										uni.setStorageSync("invitation", res.user.invitationCode);
										uni.switchTab({
											url: '/pages/index/index'
										})
									} else {
										uni.navigateTo({
											url: '/pages/public/bind'
										});
									}
								})
							}
						})
					}
				}
			},
			// 微信公众号登录
			bingwx() {
				if (this.showAgree == false) {
					uni.showToast({
						title: '请先同意《隐私政策》和《用户服务协议》',
						icon: 'none'
					})
					return
				}
				let ua = navigator.userAgent.toLowerCase();
				if (ua.indexOf('micromessenger') !== -1) {
					let openid = uni.getStorageSync('openid');
					let userId = uni.getStorageSync('userId');

					if (!openid) {
						if (window.location.href.indexOf('?code=') !== -1 || window.location.href.indexOf('&code=') !==
							-1) {
							let code;
							if (window.location.href.indexOf('?code=') !== -1) {
								code = window.location.href.split('?code=')[1].split('&')[0];
							} else {
								code = window.location.href.split('&code=')[1].split('&')[0];
							}
							let data = {
								code: code
							}
							this.$Request.get('/app/Login/getOpenId?code=' + code).then(ret => {
								if (ret.code == 0) {
									uni.setStorageSync('openid', ret.data)
									this.$Request.getT('/app/Login/openid/login?openId=' + ret.data).then(res => {
										if (res.code == 0) {
											uni.setStorageSync('sex', res.user.sex)
											uni.setStorageSync("phone", res.user.phone);
											uni.setStorageSync("userName", res.user.userName);
											uni.setStorageSync("avatar", res.user.avatar);
											uni.setStorageSync('openId', res.user.openId)
											uni.setStorageSync('token', res.token)
											uni.setStorageSync('userInfo', res.user)
											uni.setStorageSync('userId', res.user.userId)
											uni.setStorageSync('invitation', res.user.invitationCode)
											uni.setStorageSync('recycleStatus', res.user.recycleStatus ?
												res.user.recycleStatus : '0')
											uni.switchTab({
												url: '/pages/index/index'
											})
										} else {
											console.log(res.code, '111111111111111')
											uni.navigateTo({
												url: '/pages/public/bind'
											});
										}
									})
								}
							})
						} else {
							let that = this;
							// that.shows = true
							window.location.href =
								'https://open.weixin.qq.com/connect/oauth2/authorize?appid=' +
								that.$queue.getWxAppid() +
								'&redirect_uri=' +
								window.location.href.split('#')[0] +
								'&response_type=code&scope=snsapi_userinfo#wechat_redirect';
						}
					} else {
						this.$Request.getT('/app/Login/openid/login', {
							openId: openid
						}).then(res => {
							if (res.code == 0) {
								uni.setStorageSync("phone", res.user.phone);
								uni.setStorageSync("userName", res.user.userName);
								uni.setStorageSync("avatar", res.user.avatar);
								uni.setStorageSync('openId', res.user.openId)
								// uni.setStorageSync('unionId', res.data.unionId)
								uni.setStorageSync('token', res.token)
								uni.setStorageSync('userInfo', res.user)
								uni.setStorageSync('userId', res.user.userId)
								uni.setStorageSync('invitation', res.user.invitationCode)
								uni.setStorageSync('recycleStatus', res.user.recycleStatus ? res.user
									.recycleStatus : '0')
								uni.switchTab({
									url: '/pages/index/index'
								})
							} else {
								uni.navigateTo({
									url: '/pages/public/bind'
								});
							}
						})
					}
				}
			},
			//小程序微信登录后获取手机号
			getPhoneNumber: function(e) {
				if (e.detail.errMsg == 'getPhoneNumber:fail user deny') {
					console.log('用户拒绝提供手机号');
				} else {
					console.log('用户同意提供手机号');
					console.log(e)
					this.setPhoneByInsert(e.detail.encryptedData, e.detail.iv);
				}
			},
			//小程序微信登录后获取手机号
			setPhoneByInsert(decryptData, iv) {
				let data = {
					decryptData: decryptData,
					key: this.sessionkey,
					iv: iv
				};
				this.$Request.postJson('/app/Login/selectPhone', data).then(res => {
					if (res.code == 0) {
						this.phone = res.data.phoneNumber;
						this.getWeixinInfo(this.sendDataList);
					}
					// else {
					// 	uni.showToast({
					// 		title: res.msg,
					// 		icon: 'none',
					// 		duration: 2000
					// 	});
					// }
				})
			},
			//微信授权登录
			wxGetUserInfo(e) {
				if (this.showAgree == false) {
					uni.showToast({
						title: '请先同意《隐私政策》和《用户服务协议》',
						icon: 'none'
					})
					return
				}
				// wx.getUserProfile({
				// 	desc: '业务需要',
				// 	success: infoRes => {
				// 		console.log("infoRes.encryptedData__________:" + JSON.stringify(infoRes.userInfo))
				// 		let nickName = infoRes.userInfo.nickName; //昵称
				// 		let avatarUrl = infoRes.userInfo.avatarUrl; //头像
				// 		let sex = infoRes.userInfo.gender; //头像
				// 		try {
				// 			this.$queue.showLoading('正在登录中...');
				// 			this.login(nickName, avatarUrl, sex);
				// 		} catch (e) { }
				// 	}
				// })
				let params = {
					nickName: '微信用户',
					avatarUrl: this.avatar,
					sex: ''
				}
				this.login(params);
			},
			//登录
			login({
				nickName,
				avatarUrl,
				sex
			}) {
				uni.showLoading({
					title: '正在登录中...'
				})
				let that = this;
				// 1.wx获取登录用户code
				// debugger
				uni.login({
					provider: 'weixin',
					success: function(loginRes) {
						console.log(loginRes, '************')
						let data = {
							code: loginRes.code,
						}
						// return
						that.$Request.getT('/app/Login/wxLogin', data).then(res => {
							if (res.code == 0) {
								uni.hideLoading()
								uni.setStorageSync('openId', res.data.open_id)
								uni.setStorageSync('unionId', res.data.unionId)
								that.sessionkey = res.data.session_key;
								uni.setStorageSync('recycleStatus', res.data.recycleStatus ? res.data
									.recycleStatus : '0')
								let sendData = {
									openId: uni.getStorageSync('openId'),
									unionId: uni.getStorageSync('unionId'),
									userName: nickName,
									avatar: avatarUrl,
									sex: sex, //性别
									inviterCode: that.invitation //别人登录进来携带你的邀请码
								};
								that.sendDataList = sendData;
								// 1---有手机号  2---没有
								// 第一次登录获取手机号
								if (Number(res.data.isPhone) == 2) {
									that.weixinPhone = true;
									// that.getWeixinInfo(sendData);
								} else if (Number(res.data.isPhone) == 1) {
									console.log(sendData, 'sendData');
									that.getWeixinInfo(sendData);
								}
							} else {
								uni.showToast({
									icon: 'none',
									title: res.msg,
									duration: 2000
								});
							}
						})
					}
				});
			},
			//获取个人信息
			getWeixinInfo(sendData) {
				let that = this;
				uni.showLoading({
					title: '登录中...'
				});
				this.postData = {
					openId: uni.getStorageSync('openId'), //小程序openId
					unionId: uni.getStorageSync('unionId'), //unionId
					userName: sendData.userName, //微信名称
					avatar: sendData.avatar ||
						'https://tcxxgj.xianmaxiong.com/file/uploadPath/2024/10/22/55b5afaacb619fdec242f9b50cf25aeb.png', //头像
					sex: sendData.sex, //性别
					phone: that.phone,
					inviterCode: that.invitation
				};
				this.$Request.postJson('/app/Login/insertWxUser', this.postData).then(res => {
					uni.hideLoading();
					if (res.code == 0) {
						console.log(res.token, "resssssss")
						uni.setStorageSync('token', res.token)
						uni.setStorageSync('userInfo', res.user)
						uni.setStorageSync('userId', res.user.userId)
						uni.setStorageSync('invitation', res.user.invitationCode)
						uni.setStorageSync('openId', res.user.openId)
						uni.setStorageSync('recycleStatus', res.user.recycleStatus ? res.user.recycleStatus : '0')
						console.log(that.goodData, 'Object.keys(that.goodData).length')
						uni.reLaunch({
							url: '/pages/index/index'
						})
					} else {
						uni.showModal({
							showCancel: false,
							title: '登录失败',
							content: res.msg,
						});
					}
				})
			},
			// login() {
			// 	uni.navigateTo({
			// 		url: '/pages/public/loginphone'
			// 	})
			// },
			isShowAgree() {
				this.showAgree = !this.showAgree
			},
			//快捷登录
			startReg() {
				if (this.showAgree != true) {
					uni.showToast({
						title: '请同意《隐私政策》和《用户服务协议》',
						icon: 'none'
					})
					return
				}
				if (this.phoneData == '') {
					uni.showToast({
						title: '请输入手机号',
						icon: 'none'
					})
					return
				}
				if (this.verCode == '') {
					uni.showToast({
						title: '请输入验证码',
						icon: 'none'
					})
					return
				}
				let _this = this
				let inviterCode = ''
				if (_this.inviterInviterCode) {
					inviterCode = _this.inviterInviterCode
				}
				uni.getSystemInfo({
					success(ret) {
						let data = {
							// phone: _this.phoneData,
							// verificationCode: _this.verCode,
							// platform: 'H5',
							// sysPhone: ret.platform == 'ios' ? 2 : 1,
							// inviterCode: inviterCode
							msg: _this.verCode,
							password: '',
							phone: _this.phoneData,
							openId: _this.$queue.getData('openid') ? _this.$queue.getData('openid') : '',
							inviterCode: _this.invitation,
							platform: _this.platform,
							sysPhone: _this.sysphone,
							avatar: _this.avatar,
						}
						_this.$Request.postT('/app/Login/registerCode', data).then(res => {
							if (res.code == 0) {
								uni.reLaunch({
									url: '/pages/index/index'
								})
								uni.setStorageSync('token', res.token)
								uni.setStorageSync('userInfo', res.user)
								uni.setStorageSync('userId', res.user.userId)
								uni.setStorageSync('image_url', res.user.avatar ? res.user.avatar :
									'/static/logo.png');
								uni.setStorageSync('recycleStatus', res.user.recycleStatus ? res.user
									.recycleStatus : '0')
							} else {
								uni.showToast({
									title: res.msg,
									icon: 'none'
								})
							}
						})
					}
				})
			},
			sendMsg() {
				const {
					phoneData
				} = this;
				if (!phoneData) {
					this.$queue.showToast("请输入手机号");
				} else if (phoneData.length !== 11) {
					this.$queue.showToast("请输入正确的手机号");
				} else {
					this.$queue.showLoading("正在发送验证码...");
					let data = {
						phone: phoneData
					}
					this.$Request.getT(`/app/Login/sendMsg/${phoneData}/3`).then(res => {
						console.log(res)
						if (res.code === 0) {
							if (res.msg === 'register') {
								this.show = true;
							}
							this.sending = true;
							this.$queue.showToast('验证码发送成功请注意查收');
							this.$refs.runCode.$emit('runCode');
							uni.hideLoading();
						} else {
							uni.hideLoading();
							uni.showModal({
								showCancel: false,
								title: '短信发送失败',
								content: res.msg ? res.msg : '请一分钟后再获取验证码',
							});
						}
					})
				}
			},
		}
	};
</script>

<style lang="scss" scoped>
	::v-deep .dlbutton {
		border-radius: 60rpx !important;
	}

	::v-deep uni-button:after {
		border: none;
	}

	.container {
		background: #ffffff !important;
	}

	::v-deep .main-list {
		padding: 0;
	}

	::v-deep .vercode {
		color: #ffe60f;
	}

	::v-deep .dlbutton {
		background: #ffe60f;
		color: #333333 !important;
	}

	.icons {
		width: 100%;
		height: auto;
		// margin-top: 200rpx;
		text-align: center;

		image {
			width: 60rpx;
			height: 60rpx;
		}
	}

	.iconsTxt {
		width: 100%;
		text-align: center;
		margin-top: 20rpx;
		font-size: 18rpx;
		color: #999999;
	}

	.footer {
		font-size: 24rpx;
		color: #999999;
		// text-align: center;
		display: flex;
		align-items: center;
		// width: calc(100% - 220rpx);
		margin: 40rpx 0;
		justify-content: center;
	}

	.footer_weixin {
		display: flex;
		align-items: center;
		justify-content: center;
		margin: auto;
		font-size: 24upx;
		color: #999999;
		margin-top: -4%;
	}

	.confirm-btn-weixin {
		width: 200px;
		height: 42px;
		line-height: 42px;
		border-radius: 30px;
		margin-top: 40upx;
		background: -moz-linear-gradient(left, #f15b6c, #e10a07 100%);
		background: -webkit-gradient(linear, left top, left right, color-stop(0, #f15b6c), color-stop(100%, #e10a07));
		background: -webkit-linear-gradient(left, #f15b6c 0, #e10a07 100%);
		background: -o-linear-gradient(left, #f15b6c 0, #e10a07 100%);
		background: -ms-linear-gradient(left, #f15b6c 0, #e10a07 100%);
		background: linear-gradient(to left, #f15b6c 0, #e10a07 100%);
		color: #fff;
		font-size: 32upx;

		&:after {
			border-radius: 60px;
		}
	}

	.confirm-btn {
		width: 200px;
		height: 42px;
		line-height: 42px;
		border-radius: 30px;
		margin-top: 300upx;
		background: -moz-linear-gradient(left, #f15b6c, #e10a07 100%);
		background: -webkit-gradient(linear, left top, left right, color-stop(0, #f15b6c), color-stop(100%, #e10a07));
		background: -webkit-linear-gradient(left, #f15b6c 0, #e10a07 100%);
		background: -o-linear-gradient(left, #f15b6c 0, #e10a07 100%);
		background: -ms-linear-gradient(left, #f15b6c 0, #e10a07 100%);
		background: linear-gradient(to left, #f15b6c 0, #e10a07 100%);
		color: #fff;
		font-size: 32upx;

		&:after {
			border-radius: 60px;
		}
	}

	.headers {
		text-align: center;
	}

	.headers>image {
		width: 400upx;
		height: 400upx;
	}

	// .footer {
	// 	padding-left: 100upx;
	// 	margin-top: 32upx;
	// 	font-size: 24upx;
	// 	color: #666666;
	// 	text-align: center;
	// 	display: flex;
	// }

	page {
		background: #fff;
	}

	.send-msg {
		border-radius: 30px;
		color: black;
		background: white;
		height: 30px;
		font-size: 14px;
		line-height: 30px;
	}

	.bulebg {
		width: 100%;
		height: 404rpx;
		// background-image: url('https://dati.xianmxkj.com/file/uploadPath/2024/08/14/18bc8ec818bc1cf33139b6fafc04b9d5.png');
		background-size: 100% 100%;
		// background: linear-gradient(to bottom, #eaeeff, #FFFFFF);
		position: fixed;
		top: 0rpx;
		left: 0;
		right: 0;
	}

	.bg-back {
		position: flex;
		// top: 80rpx;
		left: 30rpx;
		width: 30rpx;
		height: 30rpx;
		z-index: 999;
	}

	.register {
		position: relative;
	}

	.container {
		top: 0;
		padding-top: 32upx;
		position: relative;
		width: 100%;
		height: 100%;
		overflow: hidden;

		.mp_wxBox {
			.headers {
				margin: 35% auto 50rpx;
				text-align: center;
				border-radius: 60rpx;
				width: 650rpx;
				height: 300rpx;
				line-height: 450rpx;

				image {
					width: 300rpx;
					height: 300rpx;
				}
			}

			.content {
				text-align: center;
			}

			text {
				display: block;
				color: #9d9d9d;
				margin-top: 40rpx;
			}

			.bottom {
				line-height: 80upx;
				border-radius: 80upx;
				margin: 70rpx 50rpx;
				height: 80upx;
				font-size: 35rpx;
			}
		}
	}

	.wrapper {
		position: relative;
		z-index: 90;
		background: #fff;
		padding-bottom: 20px;
	}

	.input-content {
		padding: 0 20px;
	}

	.confirm-btn {
		width: 300px;
		height: 42px;
		line-height: 42px;
		border-radius: 30px;
		margin-top: 40px;
		background: linear-gradient(to left, #3f5ecb 0, #5074FF 100%);
		color: #fff;
		// font-size: $font-lg;

		&:after {
			border-radius: 60px;
		}
	}
</style>