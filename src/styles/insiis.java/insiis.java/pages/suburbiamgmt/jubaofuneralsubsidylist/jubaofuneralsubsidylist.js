
	var aac001;
	var eac001;
	var aae135;
	var aac003;
	function doSelect(response){
		document.all.eac001.value="";
		document.all.aac001.value="";
		document.all.aae135.value="";
		document.all.aac003.value="";
		aac001=response.aac001;
		eac001=response.eac001;
		aae135=response.aae135;
		aac003=response.aac003;
		findAac001(aac001,doFindAac001Succ,doFindAac001Fial);
		
	}
	
	function doFindAac001Succ(response){
		if(!response.data){
			odin.confirm("该人员已打印领取证明!",check10);
		}else{
			document.all.eac001.value=eac001;
			document.all.aac001.value=aac001;
			document.all.aae135.value=aae135;
			document.all.aac003.value=aac003;
		}
	}
	
	function check10(btn){
		if(btn=="ok"){
			odin.reset();
		}else{
			odin.reset();
		}
	}
	
	function doFindAac001Fial(response){
		
	}
	
	//////根据镇、街道获取可选的村、社区/////////
	function getEab030(){
		odin.setSelectValue("eab030",null);
		clearEab030();
		var eab009=document.all.eab009.value;
		odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
//new YearPolicyParaBS().getYearPolicyPara("1290",sysCal.getPyym())
	}
	
	/////////清空村/社区选项///////////
	function clearEab030(){
		var store = odin.ext.getCmp("eab030_combo").store;
		var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
	}
		
	function findquery(){
		document.all.aae031.value=document.all.aae031_.value.replace(/\s|\-/g, "");//去掉所有空格及"-"
		var aae031=document.all.aae031.value.substring(0,6);
		//alert(aae031);
		findAaa038(aae031,findAaa038Succ,findAaa038Fial);
	}
	
	function findAaa038Succ(response){
		//alert(response.data);
		document.all.aaa038.value=response.data;
	}
	
	function findAaa038Fial(response){
		
	}
	
	function save(){
		odin.submit(jubaofuneralsubsidylistForm,doSuccess,null);
	}
	
	function doSuccess(rm){
//		alert("保存成功");
//		odin.reset();
		sno=rm.data
		odin.confirm("保存成功，,是否打印单据",doPrintSucc,"提示");
	}
	
	function doPrintSucc(btn){
		if(btn=="ok"){
				odin.billPrint("JX02010146","","sno "+sno,true);//打印
		}
		odin.reset();
	}

