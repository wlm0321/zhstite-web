	var aaz001;
	var aaz159;
	var aac001;
	var canSave = false;
	function doSelect(record){		
		aac001 = record.aac001;
		loadBasicMessage(aac001,loadBasicMessageSucc,failfun);		
	}
	
	
	function compute(){
		var eic023=document.all.eic023.value
		if(eic023=='10'){
			document.all.eac046.value=(
			parseFloat(Ext.getCmp("gridresult").store.data.itemAt(0).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(1).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(2).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(3).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(4).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(5).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(6).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(7).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(8).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(9).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(10).get('eia008'))
			).toFixed(2);
		}
		
	}
	
	function loadBasicMessageSucc(response){
		 aaz159=response.data.aaz159;
		 aaz001=response.data.aaz001;
		 document.all.aab001.value=response.data.aab001;
		 document.all.eae003.value=response.data.eae003;
		 aab001Change();
		 aae145Change('21');
		 canSave = true;
	}
	/**
	 * 根据领取人证件号获取银行账号信息
	 */
	function aae136change()
	{
		var aae136=document.all.aae136.value;
		getReciAcc(aae136,getReciAccSucc,null);
	}
	
	function eic023Change()
	{
		var eic023=document.all.eic023.value
		if(MDParam.param1 == "RTTRMT_CALC_CORP"){
		
			if(eic023=='10'){
				var gridresultStore=Ext.getCmp("gridresult").store;
		  		var gridresultData=new Array();  
		  		gridresultStore.removeAll();
		  		
		  		gridresultData[0]=new Ext.data.Record({});
		  		gridresultData[0].data.aaa036='101140';
		  		gridresultData[0].data.aaa037='基本养老金(其他支付)';
		  		gridresultData[0].data.eia008='0'; 
		  		
		  		gridresultData[1]=new Ext.data.Record({});
		  		gridresultData[1].data.aaa036='101141';	
		  		gridresultData[1].data.aaa037='高级职称补贴(其他支付)';
		  		gridresultData[1].data.eia008='0'; 
		  		
		  		gridresultData[2]=new Ext.data.Record({});
		  		gridresultData[2].data.aaa036='101142';	
		  		gridresultData[2].data.aaa037='军转干部市级补贴(其他支付)';
		  		gridresultData[2].data.eia008='0'; 
		  		
		  		gridresultData[3]=new Ext.data.Record({});
		  		gridresultData[3].data.aaa036='101143';	
		  		gridresultData[3].data.aaa037='政调企市级补贴(其他支付)';
		  		gridresultData[3].data.eia008='0'; 
		  		
		  		gridresultData[4]=new Ext.data.Record({});
		  		gridresultData[4].data.aaa036='101144';	
		  		gridresultData[4].data.aaa037='离休1-3个月增(其他支付)';
		  		gridresultData[4].data.eia008='0'; 
		  		
		  		gridresultData[5]=new Ext.data.Record({});
		  		gridresultData[5].data.aaa036='101145';	
		  		gridresultData[5].data.aaa037='建国前老工人1-3增(其他支付)';
		  		gridresultData[5].data.eia008='0'; 
		  		
		  		gridresultData[6]=new Ext.data.Record({});
		  		gridresultData[6].data.aaa036='101146';	
		  		gridresultData[6].data.aaa037='退休抚恤金(其他支付)';
		  		gridresultData[6].data.eia008='0'; 
		  		
		  		gridresultData[7]=new Ext.data.Record({});
		  		gridresultData[7].data.aaa036='101147';	
		  		gridresultData[7].data.aaa037='福利费(其他支付)';
		  		gridresultData[7].data.eia008='0'; 
		  		
		  		gridresultData[8]=new Ext.data.Record({});
		  		gridresultData[8].data.aaa036='101148';	
		  		gridresultData[8].data.aaa037='高龄护理补贴(其他支付)';
		  		gridresultData[8].data.eia008='0'; 
		  		
		  		gridresultData[9]=new Ext.data.Record({});
		  		gridresultData[9].data.aaa036='101149';	
		  		gridresultData[9].data.aaa037='社区综合补贴(其他支付)';
		  		gridresultData[9].data.eia008='0'; 
		  		
		  		gridresultData[10]=new Ext.data.Record({});
		  		gridresultData[10].data.aaa036='101150';	
		  		gridresultData[10].data.aaa037='国企职教幼教补贴(其他支付)';
		  		gridresultData[10].data.eia008='0'; 
		  		
		 		
		  		gridresultStore.add(gridresultData);
		  		Ext.getCmp("gridresult").store=gridresultStore;
			}else{
	  			var gridresultStore=Ext.getCmp("gridresult").store;
		  		gridresultStore.removeAll();
		  		Ext.getCmp("gridresult").store=gridresultStore;
	  		}
		
  		}
		
	}
	
	function getReciAccSucc(response)
	{
		odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		document.all.eaz049.value=response.data.eaz049;
		document.all.aae009.value=response.data.aae009;
	}
	
	function save(){
		
		var eac046=document.all.eac046.value
		var eic023=document.all.eic023.value
		var eic023=document.all.eic023.value
		if(eic023=='10'){
			var eac046s=(
			parseFloat(Ext.getCmp("gridresult").store.data.itemAt(0).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(1).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(2).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(3).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(4).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(5).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(6).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(7).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(8).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(9).get('eia008'))
			+parseFloat(Ext.getCmp("gridresult").store.data.itemAt(10).get('eia008'))
			).toFixed(2);
			if(eac046!=eac046s&&eic023=='10'){
				odin.alert("请先点击计算！");
				return;
			}
		}
		
		
		
		if(!canSave){
			odin.alert("请先查找人员信息！");
			return;
		}
		
		document.all.aac001.value=aac001;
		document.all.aaz159.value=aaz159;
		document.all.aaz001.value=aaz001;
		
		
	
		var aae145 = document.all.aae145.value;
		if(aae145 == "11"){
			var aae008 = document.all.aae008.value;	
			if(aae008 == null || aae008 == ""){
    			odin.alert("银行行号不能为空！");
    			return;
    		}	
		}
		if(aae145 == "12"){
			var eac014 = document.all.eac014.value;		
			var eac015 = document.all.eac015.value;	
			var eac016 = document.all.eac016.value;	
			if(eac014 == null || eac014 == "" || eac015 == null || eac015 == "" || eac016 == null || eac016 == ""){
				odin.alert("收款人姓名、地址、邮编不能为空！");
    			return;
			}
		}
		
		
		if(eic023=='10'){
			var gridItemStore=Ext.getCmp("gridresult").store;
			var saveData=new Array();
			var j=0;
			for(var i=0;i<gridItemStore.data.length;i++){
					saveData[j]={};
					for(k in gridItemStore.data.itemAt(i).data){
						saveData[j][k]=gridItemStore.data.itemAt(i).get(k+"");//gridItemStore.data.itemAt(i).data[k];
					}
					j++;
				}
				var store = Ext.util.JSON.encode(saveData);//把数组打包成json
			    document.all.gridresultvalue.value=store; 
		}
		
		odin.submit(benefitOtherOncePayForm,saveSuccess,failfun);
	
	}
	function saveSuccess(response){
		
		var	aaz002 = response.data;
  			odin.alert("保存成功");
 		
  			if(document.all.eae003.value=="10" || document.all.eae003.value=="13" || document.all.eae003.value=="16" ){
   			 	if(confirm("是否打印其他一次性支付结算单？")){
  					odin.billPrint("JX02010029","","YWRZID "+aaz002,false);
  					odin.billPrint("JX02010030","","YWRZID "+aaz002,false);
  					odin.billPrint("JX02010031","","YWRZID "+aaz002,false); 
  				}
  				
  			}else if(document.all.eae003.value=="90" || document.all.eae003.value=="91" || document.all.eae003.value=="92" || document.all.eae003.value=="93" ){
  				if(confirm("是否打印其他一次性支付结算单？")){
  					var gyxx='社会救助';
  				    gyxx =document.all.gyxx.value;	
  				    //alert(gyxx);
  					odin.billPrint("JX02010080","","YWRZID "+aaz002+" GYXX  "+gyxx,true);
  					odin.billPrint("JX02010081","","YWRZID "+aaz002+" GYXX  "+gyxx,true);
  					odin.billPrint("JX02010082","","YWRZID "+aaz002+" GYXX  "+gyxx,true);
  				}
  			}		
  			doOther();
		}
		
		
		
	function doOther(){
		
		
		
		
		
   			odin.reset();
		}
	function clear(){
  			odin.reset();
		}
	function failfun(response){	 
		odin.showErrorMessage(response);
		odin.reset();
		return false;
	}	
   
     function doCount(){
     	
     }
     
		
	 function doReset(){
    	odin.reset();
    }
	
  function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "31"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "21"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display=""; 
			var aaz001 = document.all.aaz001.value;
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
			getBankAccountInfo(aaz001,getInfoSucc,null); 
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		
	}
	
	function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae133.value = "";
		document.all.aae136.value = "";
		document.all.aae010.value = "";
		document.all.aae009.value = "";
		document.all.eaz049.value = "";
		odin.setSelectValue("aae008",""); 
		odin.setSelectValue("eae021",""); 
	}
	
	function eae021Change(){
		var eae021 = document.all.eae021.value;
		if(eae021 == "01"){
			document.all.aae133.value = document.all.aac003.value;
			document.all.aae136.value = document.all.aae135.value;
		}else{
			document.all.aae133.value = "";
			document.all.aae136.value = "";
		}
	}
	
	function eae055Change(){
		
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('eae056','EAE056',null,filter);
		odin.setSelectValue("eae056","");
	}
 	

