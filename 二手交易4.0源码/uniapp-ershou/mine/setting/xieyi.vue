<template>
	<view style="line-height: 26px;padding: 32upx;" class="home1">
		<view style="font-size: 28upx;" v-html="content"></view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				content: '',
				type: ''
			}
		},
		onLoad({
			type
		}) {
			this.type = type
			this.getGuize();
			switch (this.type) {
				case '515':
					uni.setNavigationBarTitle({
						title: '用户协议'
					})
					break;
				case '175':
					uni.setNavigationBarTitle({
						title: '帮助中心'
					})
					break;
				case '176':
					uni.setNavigationBarTitle({
						title: '隐私政策'
					})
					break;
				case '177':
					uni.setNavigationBarTitle({
						title: '注册协议'
					})
					break;
				case '187':
					uni.setNavigationBarTitle({
						title: '关于我们'
					})
					break;
				case '293':
					uni.setNavigationBarTitle({
						title: '用户注销协议'
					})
					break;
				case '417':
					uni.setNavigationBarTitle({
						title: '会员服务协议'
					})
					break;
				case '418':
					uni.setNavigationBarTitle({
						title: '使用服务规则'
					})
					break;
				case '511':
					uni.setNavigationBarTitle({
						title: '平台信用回收用户须知'
					})
					break;
			}
		},
		// ?type=177
		methods: {
			getGuize() {
				this.$Request.getT(`/app/common/type/` + this.type).then(res => {
					this.content = res.data.value;
				})
			}
		}
	}
</script>

<style>
	page {
		background: #FFFFFF;
	}
</style>