	var documpute = false;
	//清空操作
	function reset(){
		odin.reset();
	}
	//获取个人信息
	function findPersonInfo(response){
    	var aac001 = response.aac001;
    	if(aac001 != ""){
			getOrg(aac001, getOrgSuccess, null);		//获取单位信息
    	    document.all.aac001.value = aac001;
    	    document.all.aac003.value = response.aac003;   	    
    	    var aac007 = response.aac007 + "ss";
    	    var aac007_Ym = aac007.substring(0,6);
			document.all.aac007.value = aac007_Ym;
			
			if(aac007_Ym <= 199601){
				document.all.aae041.value = "199601";
			}
			else{
				document.all.aae041.value = document.all.aac007.value;
			}
    	}
	}
	//获取单位ID和单位名称
	function getOrgSuccess(response){
		odin.reSetSelectData('aaz001',response.data);
		odin.setSelectValue('aaz001', response.data[0].key);	//如果有多个单位，默认为第一个单位
		search();
	}
	
	//查询个人参保信息
	function search(){
		var aac001 = document.all.aac001.value;
		var aaz001 = document.all.aaz001.value;
		if(aaz001 != null && aaz001 != ""){
			getMedInsInf(aac001,aaz001,searchSuccess,null);
		}
		else{
			alert("请选择单位");
		}
	}
	//查询成功
	function searchSuccess(response){

		document.all.aaz157.value = response.data.aaz157;
		document.all.aaz159.value = response.data.aaz159;
		document.all.aae180.value = response.data.aae180;
		odin.setSelectValue('aae140', response.data.aae140);

	}
	
	//计算应补缴信息
	function Calculate(){
		var aaa121 = document.all.aaa121.value;
		var aae041 = document.all.aae041.value;
		var aae042 = document.all.aae042.value;
		var aae180 = document.all.aae180.value;
		var aaz157 = document.all.aaz157.value;
		var aaz159 = document.all.aaz159.value;
		var aae140 = document.all.aae140.value;
		var aab033 = document.all.aab033.value;
		var eaa035 = document.all.eaa035.value;
		if(aae041 == null || aae041 == ""){
			alert("请输入补缴起始年月");
		}
		else{
			var eac003;
			if(document.all.eac003.value == null || document.all.eac003.value == ""){
				eac003 = 0;
			}
			else{
				eac003 = document.all.eac003.value;
			}
			if(aae041 <= aae042){
				calculate(aaa121,aae041,aae042,aae180,aaz157,aaz159,aae140,aab033,eac003,eaa035,calSucc,null);	
			}
			else{
				alert("补缴开始年月不能大于结束年月");
			}
		}
	}
	
	function calSucc(response){
		var aae022 = 0;
		var eac003 = 0;
		for(var i = 0; i < response.data.length; i++){
			aae022 = response.data[i].aae022 + aae022;
			eac003 = response.data[i].eac003 + eac003;
			//aae058 = response.data[i].eac003 + ;
		}
		document.all.aae022.value = aae022;
		document.all.eac003.value = eac003;
		document.all.aae058.value = aae022;
		documpute = true;
	}
	
	//保存补缴申请
	function Save(){
		odin.submit(document.before200008medForm, saveSucc,null);
	}
	
	function saveSucc(rm){
		if(confirm("是否打印医保托收单？")){
  			odin.billPrint("YW01010015","","sno "+rm.data,true);
  		}
  		alert("保存成功！");
		odin.reset();
	}
	
	function query(){
		search();
	}
	function clear(){
		reset();
	}
	function compute(){
		Calculate();
	}
	function save(){
		if(documpute != true){
			alert("请先计算后,再保存!");
			return false;
		}
		Save();
	}

