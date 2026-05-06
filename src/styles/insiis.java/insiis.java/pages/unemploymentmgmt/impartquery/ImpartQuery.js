var aac001;

function retrivePersonInfo(){
	if(!document.all.search.value){
		odin.reset();
	}
	retriveAac001(document.all.search.value,retriveEab001Succ,doFail);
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
	       var  ejc016   =''; 
	       var  ajc090_1   =''; 
	       var  aae116   ='';  
	       var  ajc090   =''; 
	       var  ajc090_1   ='';  
	       	if(aae002=='' || aae002==null){
				aae002=0;
			}else{
				aae002= new String(parseInt(new String(aae002).substr(0,4)))+(new String(aae002).substr(5,2));
			}
			if(aae002_1=='' || aae002_1==null){
				aae002_1=0;
			}else{
				aae002_1= new String(parseInt(new String(aae002_1).substr(0,4)))+(new String(aae002_1).substr(5,2));
			}
	                          
	    personQuery(aac001,eab036,aac004,num,aac011,aac005,aac033,aac006,aac006_1,ejc016,aae002,aae002_1,aae116,ajc090,ajc090_1,QuerySuccess,doFail);
	
}
	


function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}


function query(){

	var eab036=document.all.eab036.value;//所属镇/街道
	var aac004=document.all.aac004.value;//性别
	var aac006=document.all.aac006.value;//出生日期
	var aac006_1=document.all.aac006_1.value;//至
	var num=document.all.num.value;//享受期限
	var ajc090=document.all.ajc090.value;//登记日期
	var ajc090_1=document.all.ajc090_1.value;//至
    var aac011=document.all.aac011.value;//文化程度
	var aac005=document.all.aac005.value;//民族
	var aac033=document.all.aac033.value;//政治面貌
	var ejc016=document.all.ejc016.value;//停发原因
	var aae002=document.all.aae002.value;//停发原因
	var aae002_1=document.all.aae002_1.value;//停发原因
	var aae116=document.all.aae116.value;//停发原因

	if(num=='' || num==null){
		num=0;
	}
	if(aac001=='' || aac001==null){
		aac001=0;
	}
	if(aae002=='' || aae002==null){
		aae002=0;
	}else{
		aae002= new String(parseInt(new String(aae002).substr(0,4)))+(new String(aae002).substr(5,2));
	}
	if(aae002_1=='' || aae002_1==null){
		aae002_1=0;
	}else{
		aae002_1= new String(parseInt(new String(aae002_1).substr(0,4)))+(new String(aae002_1).substr(5,2));
	}
	
   personQuery(aac001,eab036,aac004,num,aac011,aac005,aac033,aac006,aac006_1,ejc016,aae002,aae002_1,aae116,ajc090,ajc090_1,QuerySuccess,doFail);
}

function QuerySuccess(response){
	var payFeeLst=response.data;
	var gridItemStore=Ext.getCmp("gridItem").store;
	var itemData = new Array(payFeeLst.length);	
	var aa=0;
	for(var i=0;i<payFeeLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.ejc001 = payFeeLst[i].ejc001;
				itemData[i].data.aae002 = payFeeLst[i].aae002;	
				itemData[i].data.aac003 = payFeeLst[i].aac003;
				itemData[i].data.aac004 = payFeeLst[i].aac004;
				itemData[i].data.aae135 = payFeeLst[i].aae135;
				itemData[i].data.ajc151 = payFeeLst[i].ajc151;
				itemData[i].data.ajc076 = payFeeLst[i].ajc076;
  				itemData[i].data.hjlq = payFeeLst[i].hjlq;
				itemData[i].data.hz = payFeeLst[i].hz;
				itemData[i].data.eae007 = payFeeLst[i].eae007;
				itemData[i].data.eae008 = payFeeLst[i].eae008;
				itemData[i].data.aae116 = payFeeLst[i].aae116;
				itemData[i].data.eab036 = payFeeLst[i].eab036;
				aa=aa+1;			
	}
		document.all.count_1.value=aa;
		gridItemStore.removeAll();
		gridItemStore.add(itemData);	

}



function count(){
	
	var eab036=document.all.eab036.value;//所属镇/街道
	var aac004=document.all.aac004.value;//性别
	var aac006=document.all.aac006.value;//出生日期
	var aac006_1=document.all.aac006_1.value;//至
	var num=document.all.num.value;//享受期限
	var ajc090=document.all.ajc090.value;//登记日期
	var ajc090_1=document.all.ajc090_1.value;//至
    var aac011=document.all.aac011.value;//文化程度
	var aac005=document.all.aac005.value;//民族
	var aac033=document.all.aac033.value;//政治面貌
	var ejc016=document.all.ejc016.value;//停发原因
	var aae002=document.all.aae002.value;//停发原因
	var aae002_1=document.all.aae002_1.value;//停发原因
	var aae116=document.all.aae116.value;//停发原因

	if(num=='' || num==null){
		num=0;
	}
	if(aac001=='' || aac001==null){
		aac001=0;
	}
	
	if(aae002=='' || aae002==null){
		aae002=0;
	}else{
		aae002= new String(parseInt(new String(aae002).substr(0,4)))+(new String(aae002).substr(5,2));
	}
	if(aae002_1=='' || aae002_1==null){
		aae002_1=0;
	}else{
		aae002_1= new String(parseInt(new String(aae002_1).substr(0,4)))+(new String(aae002_1).substr(5,2));
	}
    CountQuery(aac001,eab036,aac004,num,aac011,aac005,aac033,aac006,aac006_1,ejc016,aae002,aae002_1,aae116,ajc090,ajc090_1,CountSuccess,doFail);	
}



function CountSuccess(response){
	document.all.count_1.value=response.data;

}
function expExcelData1(){
		expExcel("gridItem");
	} 


function ajc090Date(obj){
		var ajc090=document.all.ajc090.value;
		if(controlDate(obj,ajc090.length)==false){
			document.all.ajc090.value="";
		}	
	}


