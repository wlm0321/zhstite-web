	
	//清空按钮
	function clear(){
		odin.reset();
	}
	//查询
	function checkRetrieAdminAudit (response){
		document.all.aac001.value=response.aac001;
		document.all.eac001.value=response.eac001;
		document.all.aae135.value=response.aae135;
		document.all.aac003.value=response.aac003;
	 	var aac001=response.aac001;
	 	var eaz050=document.all.eaz050.value;
	 	getPayInfo(aac001,getPayInfoSuccess,null);
		getCardInfo(aac001,eaz050,getCardInfoSuccess,null);
	}
	
	//获取之前办理过的发放信息
	function getPayInfoSuccess(response){
		var gridStore=Ext.getCmp("grid").store;
			gridStore.removeAll();
		if (response.data.ad11list.length>0) {
			var rs=new Array(response.data.ad11list.length);
			for(i=0;i<response.data.ad11list.length;i++){
				rs[i]=new Ext.data.Record({});
				rs[i].data.aae036=odin.Ajax.formatDate(response.data.ad11list[i][0].aae036);
				rs[i].data.aae001=response.data.ad11list[i][1].aae001;
				rs[i].data.ead031=response.data.ad11list[i][0].ead031;
				var aae008=response.data.ad11list[i][0].aae008;
				if(aae008=='1000'){
					rs[i].data.aae008='工商银行';
				}else if(aae008=='2000'){
					rs[i].data.aae008='秀洲农业银行';
				}else if(aae008=='3000'){
					rs[i].data.aae008='建设银行';
				}else if(aae008=='2020'){
					rs[i].data.aae008='农业银行';
				}else if(aae008=='9100'){
					rs[i].data.aae008='招商银行';
				}else if(aae008=='2010'){
					rs[i].data.aae008='农行中山支行';
				}else if(aae008=='4000'){
					rs[i].data.aae008='中国银行';
				}else if(aae008=='5000'){
					rs[i].data.aae008='禾城合作银行';
				}else if(aae008=='6000'){
					rs[i].data.aae008='邮政储蓄';
				}else if(aae008=='7000'){
					rs[i].data.aae008='嘉兴银行';
				}else if(aae008=='8000'){
					rs[i].data.aae008='上海银行';
				}else if(aae008=='9000'){
					rs[i].data.aae008='交通银行';
				}else if(aae008=='9200'){
					rs[i].data.aae008='浦发银行';
				} else {
					rs[i].data.aae008=aae008;
				}
				rs[i].data.aae009=response.data.ad11list[i][0].aae009;
				rs[i].data.aae010=response.data.ad11list[i][0].aae010;
				var lx=response.data.ad11list[i][1].lx
				if(lx=='1'){
					rs[i].data.lx='政调企';
				}
				else{
					rs[i].data.lx='企业军转干';
				}
				rs[i].data.aae011=response.data.ad11list[i][2].operatorname;
			}
			gridStore.add(rs);
		}
	}
	
	//根据年份和类型查询发放金额
	function getMoney(){
		var aac001=document.all.aac001.value;
		var aae001=document.all.aae001.value;
		var lx=document.all.lx.value;
		if(aac001!=null && aac001!=""
				&& aae001!=null && aae001!=""
				&& lx!=null 
				&& (lx=="1" || lx=="2")){
			getEke032(aac001,aae001,lx,getEke032Success,null);
		} 
//		else if(aac001!=null && aac001!=""
//				&& aae001!=null && aae001!=""
//				&& lx!=null 
//				&& (lx=="4" || lx=="5" || lx == "6")){
//			getEke032(aac001,aae001,lx,getEke083Success,null);
//		} else if(aac001!=null && aac001!=""
//				&& aae001!=null && aae001!=""
//				&& lx!=null && lx=="7"){
//			getEke032(aac001,aae001,lx,getElc007Success,null);
//		}
	}
	
	function getEke032Success(response){
		if (response.data.kc33.length>0) {
			document.all.eke032.value=response.data.kc33[0].eke032;
			document.all.aaz001.value=response.data.kc33[0].aaz001;
		} else {
			document.all.eke032.value="";
			document.all.aaz001.value=null;
		}
	}
	
	//根据属性查询银行卡信息
	function getBankInfo(){
		var aac001=document.all.aac001.value;
		var eaz050=document.all.eaz050.value;
		getCardInfo(aac001,eaz050,getCardInfoSuccess,null);
	}
	
	function getCardInfoSuccess(response){
		if (response.data.kc54.length>0) {
			document.all.eaz049.value=response.data.kc54[0].eaz049;
			odin.setSelectValue("aae008",response.data.kc54[0].aae008);
			var aae009=response.data.kc54[0].aae009;
			if(aae009!=""){
				document.all.aae009.value=aae009;
			} else {
				document.all.aae009.value=response.data.kc54[0].eac014;
			}
			document.all.aae010.value=response.data.kc54[0].aae010;
		} else {
			document.all.eaz049.value="";
			document.all.aae008.value="";
			document.all.aae009.value="";
			document.all.aae010.value="";
		}
	}
	
	//保存按钮
	function save(){
		if(document.all.eke032.value != null && document.all.eke032.value != "" 
			&& document.all.eke032.value != 0.0){
			odin.submit(document.all.FeeProvideForm,savesuccess,null);
		}
		else{
			alert("发放金额不能为0或空");
		}
	}
	
	function savesuccess(){
		alert("保存成功");
		odin.reset();
	}

