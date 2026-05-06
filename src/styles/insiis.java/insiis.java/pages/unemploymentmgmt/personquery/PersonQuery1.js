var aac001;

function retrivePersonInfo(){
	if(!document.all.search.value){
		odin.reset();
	}
	retriveAac001(document.all.search.value,retriveEab001Succ,doFail);
}

function retriveInfo(response){
	aac001=response.aac001;
	if(aac001!=""){
		   var  ajc093 ='';  
	       var  eab036 ='';            
	       var  aac004 ='';           
	       var  aac011 ='';           
	       var  aac005 ='';  
	       var  aac033 ='';  
	       var  aab004 ='';             
	       var  aac006 ='';             
	       var  aac006_1 ='';          
	       var  num =0;            
	       var  ajc090 ='';  
	       var  ajc090_1   ='';
	       var  ejc004   ='';  
		personQuery(aac001,ajc093,eab036,aac004,aac011,aac005,aac033,aab004,aac006,aac006_1,num,ajc090,ajc090_1,ejc004,QuerySuccess,doFail);
	
	}
}

function retriveEab001Succ(response){
	/*var aac001=response.data;
	if(aac001 != aac001_old){
		flag1 = true;
		flag2 = true;
		flag3 = true;
	}	  
	aac001_old=aac001;
	retrieveArchives(aac001,retrieveArchivesSucc,doFail);*/
	aac001=response.data;
	Ext.getCmp('intelligentSearchBox').collapse();
	//intelligentSearch_clear();					
	Ext.getCmp('intelligentSearchBox').clearValue();
	intelligentSearch_collapseDetails();
	setTimeout(function(){odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
	                   {'personId':aac001},
	                   intelligentSearch_setPersonDetails,
	                   null);},200);
	       var  ajc093 ='';  
	       var  eab036 ='';            
	       var  aac004 ='';           
	       var  aac011 ='';           
	       var  aac005 ='';  
	       var  aac033 ='';  
	       var  aab004 ='';             
	       var  aac006 ='';             
	       var  aac006_1 ='';          
	       var  num =0;            
	       var  ajc090 ='';  
	       var  ajc090_1   ='';
	       var  ejc004   ='';                          
	personQuery(aac001,ajc093,eab036,aac004,aac011,aac005,aac033,aab004,aac006,aac006_1,num,ajc090,ajc090_1,ejc004,QuerySuccess,doFail);
	                            
}

function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}

function query(){

	var ajc093=document.all.ajc093.value;//失业原因
	var eab036=document.all.eab036.value;//所属镇/街道
	var aac004=document.all.aac004.value;//性别
	var aac011=document.all.aac011.value;//文化程度
	var aac005=document.all.aac005.value;//民族
	var aac033=document.all.aac033.value;//政治面貌
	var aab004=document.all.aab004.value;//用工单位
	var aac006=document.all.aac006.value;//出生日期
	var aac006_1=document.all.aac006_1.value;//至
	var num=document.all.num.value;//享受期限
	var ajc090=document.all.ajc090.value;//登记日期
	var ajc090_1=document.all.ajc090_1.value;//至
	var ejc004=document.all.ejc004.value;//至
	if(num=='' || num==null){
		num=0;
	}
	if(aac001=='' || aac001==null){
		aac001=0;
	}
	personQuery(aac001,ajc093,eab036,aac004,aac011,aac005,aac033,aab004,aac006,aac006_1,num,ajc090,ajc090_1,ejc004,QuerySuccess,doFail);
	
}
function QuerySuccess(response){
	
	var payFeeLst=response.data;
	var gridItemStore=Ext.getCmp("gridItem").store;
	var itemData = new Array(payFeeLst.length);	
	var aa=0;
	for(var i=0;i<payFeeLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.ejc001 = payFeeLst[i].ejc001;
				itemData[i].data.aac003 = payFeeLst[i].aac003;
				itemData[i].data.aac004 = payFeeLst[i].aac004;
				itemData[i].data.aae135 = payFeeLst[i].aae135;			
				itemData[i].data.aac006 = new String(parseInt(new String(payFeeLst[i].aac006).substr(0,4)))+"-"+(new String(payFeeLst[i].aac006)).substr(4,2);
				itemData[i].data.aab004 = payFeeLst[i].aab004;
				itemData[i].data.ejc006 = payFeeLst[i].ejc006;
				itemData[i].data.ajc092 = payFeeLst[i].ajc092;
				itemData[i].data.ajc093 = payFeeLst[i].ajc093;
				itemData[i].data.ejc004 = payFeeLst[i].ejc004;
				itemData[i].data.ajc097 = payFeeLst[i].ajc097;
				itemData[i].data.ajc059 = payFeeLst[i].ajc059;
				itemData[i].data.hjlq = payFeeLst[i].hjlq;
				itemData[i].data.hz = payFeeLst[i].hz;
				itemData[i].data.eae007 = payFeeLst[i].eae007;
				itemData[i].data.eae008 = payFeeLst[i].eae008;
				itemData[i].data.aac011 = payFeeLst[i].aac011;
				itemData[i].data.aac005 = payFeeLst[i].aac005;
				itemData[i].data.eac008 = payFeeLst[i].eac008;
				itemData[i].data.aac033 = payFeeLst[i].aac033;
				itemData[i].data.aae005 = payFeeLst[i].aae005;
				itemData[i].data.aae006 = payFeeLst[i].aae006;
				itemData[i].data.eab036 = payFeeLst[i].eab036;
				itemData[i].data.aae013 = payFeeLst[i].aae013;	
				aa=aa+1;
				
	}
		document.all.count_1.value=aa;
		gridItemStore.removeAll();
		gridItemStore.add(itemData);	
		
		
}
function doFail	(response){
	odin.showErrorMessage(response);
	odin.reset();
}

function ajc090Date(obj){
		var ajc090=document.all.ajc090.value;
		if(controlDate(obj,ajc090.length)==false){
			document.all.ajc090.value="";
		}	
	}
function count(){
	
		var ajc093=document.all.ajc093.value;//失业原因
	var eab036=document.all.eab036.value;//所属镇/街道
	var aac004=document.all.aac004.value;//性别
	var aac011=document.all.aac011.value;//文化程度
	var aac005=document.all.aac005.value;//民族
	var aac033=document.all.aac033.value;//政治面貌
	var aab004=document.all.aab004.value;//用工单位
	var aac006=document.all.aac006.value;//出生日期
	var aac006_1=document.all.aac006_1.value;//至
	var num=document.all.num.value;//享受期限
	var ajc090=document.all.ajc090.value;//登记日期
	var ajc090_1=document.all.ajc090_1.value;//至
	var ejc004=document.all.ejc004.value;//至
	if(num=='' || num==null){
		num=0;
	}
	if(aac001=='' || aac001==null){
		aac001=0;
	}
	CountQuery(aac001,ajc093,eab036,aac004,aac011,aac005,aac033,aab004,aac006,aac006_1,num,ajc090,ajc090_1,ejc004,CountSuccess,doFail);
	
}


function CountSuccess(response){
	document.all.count_1.value=response.data;

}
function expExcelData1(){
		expExcel("gridItem");
	} 

