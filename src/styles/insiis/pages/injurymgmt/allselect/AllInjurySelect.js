function doSelect(record,regdata){
	document.all.aac001.value= record.aac001;
	var aac001=document.all.aac001.value;
	doCount(aac001,doCountSucc,doCountFail);
}

function doCountSucc(response){
	var ad11ListStore=Ext.getCmp("ad11list").store;
  	var ad11ListData=new Array(response.data.length);
  	for(var i=0;i<response.data.length;i++){
  		ad11ListData[i]=new Ext.data.Record({});
  		document.all.aaz127.value=response.data[i].aaz127;
  		ad11ListData[i].data.aaz127=response.data[i].aaz127;//工伤认定ID
  	    ad11ListData[i].data.alc020=response.data[i].alc020;//工伤发生时间
  	    ad11ListData[i].data.ala040=response.data[i].ala040;//伤残等级
  		ad11ListData[i].data.elc054=response.data[i].elc054;//交通事故
  		ad11ListData[i].data.aaz001=response.data[i].aaz001;//单位ID
  		ad11ListData[i].data.aab001=response.data[i].aab001;//单位编码
  		ad11ListData[i].data.aab004=response.data[i].aab004;//单位名称
  	}    
  	ad11ListStore.removeAll();   			
  	ad11ListStore.add(ad11ListData);  	
}
function doCountFail(){
	alert("查询出错，请与管理员联系");
}
function doReset(){
	odin.reset();
}

	function doubleclick(){
//		var grid = Ext.getCmp('mygroupBox2');
// 		var response = grid.getSelectionModel().getSelections()[0];
//		if(confirm("是否打印工伤保险待遇拨付单？")){
//  			odin.billPrint("JX02010025","","YWRZID "+response.data.aaz127,true);
//  		}
		var grid = Ext.getCmp('ad11list');
 		var response = grid.getSelectionModel().getSelections()[0];
 		selectChanges();
 		document.all.aaz127.value=response.data.aaz127;
 		selectChange(document.all.aac001.value,response.data.aaz127,secc,Fai);
	}
	function secc(response){
	
	var ad11ListStore=Ext.getCmp("grid1").store;
  	var ad11ListData=new Array(response.data.length);
  	for(var i=0;i<response.data.length;i++){
  		ad11ListData[i]=new Ext.data.Record({});
  		//ad11ListData[i].data.aaz127=response.data[i].aaz127;//工伤认定ID
  		ad11ListData[i].data.aae002=response.data[i].aae002;//业务年月
  		ad11ListData[i].data.aaz002=response.data[i].aaz002;//业务日志ID
  		ad11ListData[i].data.aaa121=response.data[i].aaa121;//业务类型
  		if(response.data[i].aaa121!='L10004'){
  		if(response.data[i].aaa036=='300003'){
  			ad11ListData[i].data.ycxscbzj=response.data[i].aae019;//一次性伤残补助金
  			ad11ListData[i].data.szf=0.0;
  			ad11ListData[i].data.ycxgwbzj=0.0;
  		}else if(response.data[i].aaa036=='300101'){
  			ad11ListData[i].data.ycxscbzj=0.0;
  			ad11ListData[i].data.szf=response.data[i].aae019;//丧葬费
  			ad11ListData[i].data.ycxgwbzj=0.0;
  		}else if(response.data[i].aaa036=='300102'){
  			ad11ListData[i].data.ycxscbzj=0.0;
  			ad11ListData[i].data.szf=0.0;
  			ad11ListData[i].data.ycxgwbzj=response.data[i].aae019;//一次性工亡补助金
  		}else if(response.data[i].aaa036=='305010'){
  			ad11ListData[i].data.ycxylbz=response.data[i].aae019;//一次性医疗补助金
  		}else{
  			ad11ListData[i].data.ycxscbzj=0.0;
  			ad11ListData[i].data.szf=0.0;
  			ad11ListData[i].data.ycxgwbzj=0.0;
  		}
  			ad11ListData[i].data.elc014=response.data[i].elc014;//一次性支付待遇
  		}else{
  		    ad11ListData[i].data.elc014=response.data[i].aae019;//一次性支付待遇
  		    ad11ListData[i].data.ycxscbzj=0.0;
  			ad11ListData[i].data.szf=0.0;
  			ad11ListData[i].data.ycxgwbzj=0.0;
  		}
  		ad11ListData[i].data.dsfzf=response.data[i].dsfzf;//第三方支付
  		ad11ListData[i].data.elc072=response.data[i].elc072;//补差总额
  		//ad11ListData[i].data.elc014=response.data[i].elc014;//一次性支付待遇
  		ad11ListData[i].data.eac050=response.data[i].eac050;//一次性供养待遇
  		ad11ListData[i].data.elc005=response.data[i].elc005;//目录外费用
  		ad11ListData[i].data.elc007=response.data[i].elc007;//实际报销总金额
  		ad11ListData[i].data.elc075=response.data[i].elc075;//鉴定费
  		ad11ListData[i].data.elc004=response.data[i].elc004;//医疗费用总额
  		ad11ListData[i].data.alc178=response.data[i].alc178;//辅助器具费用
  	}    
  	ad11ListStore.removeAll();   			
  	ad11ListStore.add(ad11ListData);  	
	}
	function Fai(){
		alert("查询出错 请与管理员联系");
	}
	//双击时展开列表
	function selectChanges(){
		Ext.getCmp('mygroupBox2').show();
		document.getElementById("grid1").style.display=""; 
	}

	//按业务年月排列
	function selectLC(){
		var aae002 = document.all.aae002.value;
		var aac001 = document.all.aac001.value;
		var aaz127 = document.all.aaz127.value; 
		selectAAE002(aac001,aaz127,aae002,seccs,Fai);
	}
	function seccs(response){
	
	var ad11ListStore=Ext.getCmp("grid1").store;
  	var ad11ListData=new Array(response.data.length);
  	for(var i=0;i<response.data.length;i++){
  		ad11ListData[i]=new Ext.data.Record({});
  		ad11ListData[i].data.check=true;
  		//ad11ListData[i].data.aaz127=response.data[i].aaz127;//工伤认定ID
  		ad11ListData[i].data.aae002=response.data[i].aae002;//业务年月
  		ad11ListData[i].data.aaz002=response.data[i].aaz002;//业务日志ID
  		ad11ListData[i].data.aaa121=response.data[i].aaa121;//业务类型
  		if(response.data[i].aaa121!='L10004'){
  		if(response.data[i].aaa036=='300003'){
  			ad11ListData[i].data.ycxscbzj=response.data[i].aae019;//一次性伤残补助金
  			ad11ListData[i].data.szf=0.0;
  			ad11ListData[i].data.ycxgwbzj=0.0;
  		}else if(response.data[i].aaa036=='300101'){
  			ad11ListData[i].data.ycxscbzj=0.0;
  			ad11ListData[i].data.szf=response.data[i].aae019;//丧葬费
  			ad11ListData[i].data.ycxgwbzj=0.0;
  		}else if(response.data[i].aaa036=='300102'){
  			ad11ListData[i].data.ycxscbzj=0.0;
  			ad11ListData[i].data.szf=0.0;
  			ad11ListData[i].data.ycxgwbzj=response.data[i].aae019;//一次性工亡补助金
  		}else{
  			ad11ListData[i].data.ycxscbzj=0.0;
  			ad11ListData[i].data.szf=0.0;
  			ad11ListData[i].data.ycxgwbzj=0.0;
  		}
  			ad11ListData[i].data.elc014=response.data[i].elc014;//一次性支付待遇
  		}else{
  		    ad11ListData[i].data.elc014=response.data[i].aae019;//一次性支付待遇
  		    ad11ListData[i].data.ycxscbzj=0.0;
  			ad11ListData[i].data.szf=0.0;
  			ad11ListData[i].data.ycxgwbzj=0.0;
  		}
		ad11ListData[i].data.dsfzf=response.data[i].dsfzf;//第三方支付
  		ad11ListData[i].data.elc072=response.data[i].elc072;//补差总额
  	
  		ad11ListData[i].data.eac050=response.data[i].eac050;//一次性供养待遇
  		ad11ListData[i].data.elc005=response.data[i].elc005;//目录外费用
  		ad11ListData[i].data.elc007=response.data[i].elc007;//实际报销总金额
  		ad11ListData[i].data.elc075=response.data[i].elc075;//鉴定费
  		ad11ListData[i].data.elc004=response.data[i].elc004;//医疗费用总额
  		ad11ListData[i].data.alc178=response.data[i].alc178;//辅助器具费用
  	}    
  	ad11ListStore.removeAll();   			
  	ad11ListStore.add(ad11ListData);  	
	}
	//打印
	function DoCount(response){
		var addStore = Ext.getCmp('grid1').store;	
		var listData = new Array(); 
		var aac001=0;
		var aaz127=0; 
		var aac001=0; 
		var aaa121='';
		var YWRZID1=0;
		var YWRZID2=0;
		var YWRZID3=0;
		var YWRZID4=0;
		var YWRZID5=0;
		var YWRZID6=0;
		var YWRZID7=0;
		var YWRZID8=0;
		var j=0; 
		var total = 0;
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == true){
				listData[j]={};				
				listData[j].aac001=addStore.data.itemAt(i).get('aac001');
				listData[j].aaz127=addStore.data.itemAt(i).get('aaz127');
				listData[j].check=addStore.data.itemAt(i).get('check');
				listData[j].aae002=addStore.data.itemAt(i).get('aae002');
				if(addStore.data.itemAt(i).get('aaa121')=='L10003' || addStore.data.itemAt(i).get('aaa121')=='L10025'){
					YWRZID1=addStore.data.itemAt(i).get('aaz002');
				}else if(addStore.data.itemAt(i).get('aaa121')=='L10002'){
					YWRZID2=addStore.data.itemAt(i).get('aaz002');
				}else if(addStore.data.itemAt(i).get('aaa121')=='L10004'){
					YWRZID3=addStore.data.itemAt(i).get('aaz002');
				}else if(addStore.data.itemAt(i).get('aaa121')=='L10009'){
					YWRZID4=addStore.data.itemAt(i).get('aaz002');
				}else if(addStore.data.itemAt(i).get('aaa121')=='L20001'){
					YWRZID5=addStore.data.itemAt(i).get('aaz002');
				}else if(addStore.data.itemAt(i).get('aaa121')=='L10014'){
					YWRZID6=addStore.data.itemAt(i).get('aaz002');
				}else if(addStore.data.itemAt(i).get('aaa121')=='L10029'){
					YWRZID7=addStore.data.itemAt(i).get('aaz002');
				}else if(addStore.data.itemAt(i).get('aaa121')=='L10030'){
					YWRZID8=addStore.data.itemAt(i).get('aaz002');
				}
				listData[j].aaa121=addStore.data.itemAt(i).get('aaa121');
				j++;
			   }
		}	
		if(confirm("是否打印工伤保险待遇拨付单？")){
  			odin.billPrint("JX02010025","","YWRZID1 "+YWRZID1+" YWRZID2 "+YWRZID2+" YWRZID3 "+YWRZID3+" YWRZID4 "+YWRZID4+" YWRZID5 "+YWRZID5+" YWRZID6 "+YWRZID6+" YWRZID7 "+YWRZID7+" YWRZID8 "+YWRZID8,true);
  		}	
	}
	

function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
		var check=Ext.getCmp('grid1').store.data.itemAt(rowIndex).get("check");
		var aaz127=document.all.aaz127.value;
		var aae002=Ext.getCmp('grid1').store.data.itemAt(rowIndex).get("aae002");
}

function allcheckBoxClick(gridName,dataIndex){
     for(var h=0;h<Ext.getCmp("grid1").store.data.length;h++){
     	var check=Ext.getCmp("grid1").store.data.itemAt(h).get("check");
		var aaz127=Ext.getCmp("grid1").store.data.itemAt(h).get("aaz127");
		var aae002=Ext.getCmp("grid1").store.data.itemAt(h).get("aae002");
}
}

