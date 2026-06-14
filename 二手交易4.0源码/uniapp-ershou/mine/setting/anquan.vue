<template>
	<view style="font-size: 14px;line-height: 26px;" class="home1">
		<!-- <view style="font-size: 28upx;" v-html="contentImg"></view> -->
		<image :src="contentImg" mode="" style="margin: auto;width: 100%;height: 94.5vh;"></image>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				contentImg: ''
			}
		},
		onLoad() {
			this.getGuize();
		},
		methods: {
			getGuize() {
				this.$Request.getT('/app/common/type/512').then(res => {
					if (res.code == 0) {
						this.contentImg = res.data.value;
					}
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