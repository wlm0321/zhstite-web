	
	function save(){
		if(document.all.aac001.value != null && document.all.aac001.value != ""){
			odin.submit(document.all.thisForm,savesuccess,null);
		}
		else{
			alert("请选择人员");
		}
	}
	function savesuccess(){
		alert("保存成功");
		odin.reset();
	}
	
	function deleteInfo(){
		if(document.all.ekz041.value != null && document.all.ekz041.value != ""){
			document.all.flag.value = "1";
			odin.submit(document.all.thisForm,delSuccess,dofail,null);
		}
		else{
			alert("没有数据！");
		}
	}
	function delSuccess(){
		alert("操作成功！");
		odin.reset();
	 }
	 
	function dofail (response){
   		odin.showErrorMessage(response);
   		odin.reset();
   	}
	 
	function checkRetrieAdminAudit (response){	
		//界面数据清空
		document.all.eac101yb.value = "";
		document.all.aae014yb.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.eac014.value = "";
		document.all.tel.value = "";
		document.all.Aae005dy.value = "";
		document.all.Aae005zj.value = "";
		document.all.Eac101zj.value = "";
		document.all.Aae006dy.value = "";
		document.all.Aae007dy.value = "";
		
		var aac001 = document.all.aac001.value;
		document.all.aac001.value=response.aac001;
		document.all.eac001.value=response.eac001;
		document.all.aae135.value=response.aae135;
		document.all.aac003.value=response.aac003;
	 	var aac001= response.aac001;
	    if(aac001!=""&& aac001 != null){
	    	var bsdto={};
	      		bsdto.aac001=aac001;
			getcheckRetrieAdminAudit(bsdto,getcheckRetrieAdminAuditSuccess,fail);
     	 }
     	 
     	 //医保联系地址(同邮寄地址登记模块)
     	 getEac015(aac001,getEac015Success,null);
     	 //医保邮政编码(同邮寄地址登记模块)
     	 getEac016(aac001,getEac016Success,null);
     	 //医保邮寄收款人姓名(同邮寄地址登记模块)
     	 getEac014(aac001,getEac014Success,null);
     	 
     	 //市民卡绑定手机
     	 getTelToAcc001(aac001,getTelToAcc001Success,null);
     	 //养老待遇联系电话
     	 getAae005dy(aac001,getAae005dySuccess,null);
     	 //养老征缴固定电话
     	 getAae005zj(aac001,getAae005zjSuccess,null);
     	 //养老征缴手机
     	 getEac101zj(aac001,getEac101zjSuccess,null);
     	 //养老待遇家庭地址
     	 getAae006dy(aac001,getAae006dySuccess,null);
     	 //养老待遇邮政编码
     	 getAae007dy(aac001,getAae007dySuccess,null);
     	
 		
 		
	 }
	function fail(response){
 
	}
	function getcheckRetrieAdminAuditSuccess(response){
		if (response.data != null && response.data !='') {
//			document.all.aac001.value=response.data.aac001;
//			document.all.aae005.value=response.data.aae005;
//			document.all.aae006.value=response.data.aae006;
//			document.all.aae007.value=response.data.aae007;
//    		document.all.eac101.value=response.data.eac101;
//    		document.all.eac102.value=response.data.eac102;
//			document.all.aae013.value=response.data.aae013;
//			document.all.aae014.value=response.data.aae014;
//			document.all.aae015.value=response.data.aae015;
//			document.all.aae016.value=response.data.aae016;
			document.all.ekz041.value=response.data.ekz041;
			document.all.eac101yb.value=response.data.eac101;
			document.all.aae014yb.value=response.data.aae014;
		}
	}
	
	function getEac015Success(response){
		if(response.data != null && response.data != ''){
			document.all.eac015.value = response.data;
		}
	}
	
	function getEac016Success(response){
		if(response.data != null && response.data != ''){
			document.all.eac016.value = response.data;
		}
	}
	function getEac014Success(response){
		if(response.data != null && response.data != ''){
			document.all.eac014.value = response.data;
		}
	}
	
	
	function getTelToAcc001Success(response){
		if(response.data != null && response.data != ''){
			document.all.tel.value = response.data;
		}
	}
	function getAae005dySuccess(response){
		if(response.data != null && response.data != ''){
			document.all.Aae005dy.value = response.data;
		}
	}
	function getAae005zjSuccess(response){
		if(response.data != null && response.data != ''){
			document.all.Aae005zj.value = response.data;	
		}
	}
	function getEac101zjSuccess(response){
		if(response.data != null && response.data != ''){
			document.all.Eac101zj.value = response.data;	
		}
	}
	function getAae006dySuccess(response){
		if(response.data != null && response.data != ''){
			document.all.Aae006dy.value = response.data;
		}
	}
	function getAae007dySuccess(response){
		if(response.data != null && response.data != ''){
			document.all.Aae007dy.value = response.data;	
		}
	}
	
	function printylz(){
		var aac001=document.all.aac001.value;
		if(aac001==null || aac001==''){
			alert('请选择人员');
			return false;
		}
		odin.billPrint("JX03010036","","aac001 "+aac001,true);
	}
	function printlxylz(){
		var aac001=document.all.aac001.value;
		if(aac001==null || aac001==''){
			alert('请选择人员');
			return false;
		}
		odin.billPrint("JX03010037","","aac001 "+aac001,true);
	}
	 
	 
	 
	 

