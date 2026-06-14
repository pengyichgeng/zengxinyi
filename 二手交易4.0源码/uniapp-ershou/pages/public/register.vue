<template>
	<view class="container">
		<view class="bulebg"></view>
		<view @click="navBack()">
			<image src="../../static/zf/back.png" class="bg-back" :style="{top:searchBarTop + searchBarHeight - 20 + 'px'}">
			</image>
		</view>

		<view class="wrapper">
			<view style="margin-left: 50upx;color: #333333;font-size: 42upx;font-weight: 500;padding-top:200rpx;">
				<view style="">您好！ </view>
				<view style="margin-top: 20upx;">欢迎来到{{appName}}</view>
			</view>

			<view style="margin:104rpx 50rpx 0;">

				<wInput v-model="userName" placeholder="请输入用户名" :dataKey="userName"></wInput>

				<wInput v-model="phone" type="number" maxlength="11" placeholder="请输入手机号" :dataKey="phone" isShowCode
					ref="runCode" @setCode="sendMsgs()"></wInput>

				<wInput v-model="code" type="number" maxlength="6" placeholder="请输入手机验证码" :dataKey="code">
				</wInput>

				<wInput v-model="password" type="password" maxlength="20" placeholder="请设置密码" :dataKey="password"
					:isReturn="true" @toLogin="toLogin"></wInput>
				<view>
					<wInput v-model="invitation" :dataKey="invitation" maxlength="6" placeholder="请填写邀请码(选填)" :isReturn="true"
						@toLogin="toLogin"></wInput>
				</view>
			</view>
			<button class="confirm-btn" @click="toLogin">立即注册</button>
			<view class="footer">
				<u-checkbox-group placement="column" @change="checkboxChange">
					<u-checkbox shape="circle" :customStyle="{marginBottom: '1px'}" size="13" v-model="checkboxValue1"
						activeColor="#27ae60" :name="label">
					</u-checkbox>
				</u-checkbox-group>
				<text style="margin-left: 10upx;">登录/注册代表你同意</text>
				<navigator url="/mine/setting/mimi" open-type="navigate"><text style="color: #27AE60;">《隐私政策》</text>及
				</navigator>
				<navigator url="/mine/setting/xieyi?type=177" open-type="navigate"><text style="color: #27AE60;">《注册协议》</text>
				</navigator>
			</view>
		</view>
	</view>
</template>

<script>
	import wInput from '@/components/watch-login/watch-input.vue' //input
	export default {
		components: {
			wInput
		},
		data() {
			return {
				iconphone: '/static/images/zf/sjh.png',
				iconmsg: '/static/images/zf/msg.png',
				iconyhm: '/static/images/zf/yhm.png',
				iconyqm: '/static/images/zf/yqm.png',
				iconyzm: '/static/images/zf/yzm.png',

				userName: '',
				showAgree: false,
				code: '',
				phone: '',
				password: '',
				required: '否',
				sending: false,
				sendTime: '获取验证码',
				count: 60,
				relation: "",
				state: '',
				invitation: '', //用户填写的邀请码
				platform: '',
				platformApp: '',
				searchBarTop: 60, //搜索栏的外边框高度，单位px
				searchBarHeight: 0, //搜索栏的高度，单位px
				avatar: 'https://tcxxgj.xianmaxiong.com/file/uploadPath/2024/10/22/55b5afaacb619fdec242f9b50cf25aeb.png',
				sysphone: '1',
				invitationCode: '', //官方
				appName: '',
				checkboxValue1: ['1'],
				// 基本案列数据
				checkboxList1: [{
					name: '2'
				}],
				label: false
			};
		},
		onLoad(option) {
			console.log(option, "页面传值")
			if (option.invitation) {
				this.invitationCode = option.invitation
				this.invitation = option.invitation
			}
			//查询官方邀请码
			let yqm = '';
			this.$Request.getT('/app/common/type/509').then(res => {
				if (res.code == 0) {
					yqm = res.data.value
				}
			});
			this.invitationCode = uni.getStorageSync('invitationCode') ? uni.getStorageSync('invitationCode') : yqm
			console.log(this.invitationCode, "invitationCodeinvitationCode")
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
			// #ifdef MP-WEIXIN
			let topHeight = uni.getSystemInfoSync().statusBarHeight
			let menuButtonInfo = uni.getMenuButtonBoundingClientRect();
			this.searchBarTop = topHeight;
			this.searchBarHeight = menuButtonInfo.height;
			// #endif
			// app名称
			this.$Request.getT('/app/common/type/818').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.appName = res.data.value
					}
				}
			});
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
			isShowAgree() {
				//是否选择协议
				this.showAgree = !this.showAgree;
			},
			sendMsgs() {
				const {
					phone
				} = this;
				if (!phone) {
					this.$queue.showToast('请输入手机号');
				} else if (phone.length !== 11) {
					this.$queue.showToast('请输入正确的手机号');
				} else {
					this.$queue.showLoading('正在发送验证码...');
					let data = {
						phone: phone
					}
					this.$Request.getT(`/app/Login/sendMsg/${phone}/3`).then(res => {
						console.log(res)
						if (res.code === 0) {
							this.sending = true;
							this.$queue.showToast('验证码发送成功请注意查收');
							this.$refs.runCode.$emit('runCode');
							uni.hideLoading();
						} else {
							uni.hideLoading();
							uni.showModal({
								showCancel: false,
								title: '短信发送失败',
								content: res.msg ? res.msg : '请一分钟后再获取验证码'
							});
						}
					})
				}
			},
			inputChange(e) {
				const key = e.currentTarget.dataset.key;
				this[key] = e.detail.value;
			},
			navBack() {
				uni.navigateBack();
			},

			navTo(url) {
				uni.navigateTo({
					url
				});
			},
			toLogin() {
				const {
					userName,
					phone,
					password,
					code,
					showAgree,
					invitation,
				} = this;
				if (!userName) {
					this.$queue.showToast('请输入用户名');
				} else if (!phone) {
					this.$queue.showToast('请输入手机号');
				} else if (!code) {
					this.$queue.showToast('请输入验证码');
				} else if (!password) {
					this.$queue.showToast('请设置密码');
				} else if (password.length < 6) {
					this.$queue.showToast('密码位数必须大于六位');
				} else if (!showAgree) {
					this.$queue.showToast('请先同意《协议》');
				} else {
					this.logining = true;
					this.$queue.showLoading('注册中...');
					let data = {
						msg: code,
						userName: userName,
						password: password,
						phone: phone,
						openId: this.$queue.getData('openid') ? this.$queue.getData('openid') : '',
						inviterCode: this.invitation ? this.invitation : this.invitationCode,
						platform: this.platform,
						avatar: this.avatar,
						sysPhone: this.sysphone
					}
					this.$Request.postT('/app/Login/registerCode', data).then(res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.setStorageSync('token', res.token)
							uni.setStorageSync('userInfo', res.user)
							uni.setStorageSync('userId', res.user.userId)
							uni.setStorageSync('image_url', res.user.avatar ? res.user.avatar : '/static/logo.png');
							uni.setStorageSync('recycleStatus', res.user.recycleStatus ? res.user.recycleStatus : '0')
							uni.getStorageSync('invitation', res.user.invitationCode)
							uni.switchTab({
								url: '/pages/mine/mine'
							})
						} else {
							uni.showModal({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			},
		}
	};
</script>

<style lang="scss" scoped>
	page {
		height: 100%;
		background: #ffffff;
	}

	::v-deep.main-list {
		padding: 0;
	}

	::v-deepuni-button:after {
		border: none;
	}

	::v-deep.vercode {
		color: #27AE60;
	}

	.container {
		background: #ffffff !important;
	}

	.bulebg {
		width: 100%;
		height: 600rpx;
		// background-image: url('/static/images/my/dlbg.png');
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

	.footer {
		margin-top: 32upx;
		text-align: center;
		display: flex;
		align-items: center;
		justify-content: center;
		color: #999999;
		font-size: 24rpx;
	}

	.send-msg {
		border-radius: 30px;
		color: white;
		height: 30px;
		font-size: 10px;
		line-height: 30px;
		background: #fd6416;
	}


	.container {
		padding-top: 32upx;
		position: relative;
		width: 100%;
		height: 100%;
		overflow: hidden;
	}

	.wrapper {
		position: relative;
		z-index: 90;
		padding-bottom: 20px;
	}


	.input-content {
		padding: 32upx 80upx;
	}


	.confirm-btn {
		width: calc(100% - 100rpx);
		height: 88rpx;
		line-height: 88rpx;
		border-radius: 60upx;
		margin-top: 140upx;
		background: #27AE60;
		color: #333333;
		font-size: 32upx;

		&:after {
			border-radius: 60px;
		}
	}
</style>