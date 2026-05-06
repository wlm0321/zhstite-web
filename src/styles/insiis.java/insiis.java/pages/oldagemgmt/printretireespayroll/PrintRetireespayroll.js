	var canSave=false;
	var aac001;
	var eae003;
	  var aic161;
function checkEnterbenefitConfirm(response){
	

	var start =parseInt(new String(document.all.start.value).substr(0,4)+new String(document.all.start.value).substr(5,2));
	var  end =document.all.end.value;
	var yn=document.all.yn.value;

	if(end==null || end==""){
		end='';
	}else{
		   end=parseInt(new String(document.all.end.value).substr(0,4)+ new String(document.all.end.value).substr(5,2));
	}
	 aac001=response.aac001;
	 if(yn==""){
	 	alert("请先选择是否包括补发！");
	 	return;
	 }
	canEnjoyFixBenefit(aac001,start,end,yn,canEnjoyFixBenefitSuccess,doFail);
	
	
}

function canEnjoyFixBenefitSuccess(response){ 
	var temp = Date.addMonthYM(SysParam.pjym,1);
	var onData = new Array();
	var stopData = new Array();
  	var griddataStore=Ext.getCmp("project").store;
	var j=0;
	var k=0;
	
	for(var i=0;i<response.data.oldLst.length;i++){
  		if(response.data.oldLst[i].aae042==null || response.data.oldLst[i].aae042=="" ||response.data.oldLst[i].aae042==0){ 			
 			onData[k]=new Ext.data.Record({});
 			onData[k].data.aaa036=response.data.oldLst[i].aaa036;
 			onData[k].data.aaa037=response.data.oldLst[i].aaa037;
 			onData[k].data.eae005=response.data.oldLst[i].eae005;
 			onData[k].data.aae041=response.data.oldLst[i].aae041;
 			onData[k].data.aae019=response.data.oldLst[i].aae019;
 			onData[k].data.aae042="";
 			onData[k].data.hz="在发";
 			k++;
 		}else{
 			var aae042=response.data.oldLst[i].aae042;
 			if(parseInt(temp) > parseInt(aae042)){
 				stopData[j]=new Ext.data.Record({});
 				stopData[j].data.aaa036=response.data.oldLst[i].aaa036;
 				stopData[j].data.aaa037=response.data.oldLst[i].aaa037;
 				stopData[j].data.eae005=response.data.oldLst[i].eae005;
 				stopData[j].data.aae041=response.data.oldLst[i].aae041;
 				stopData[j].data.aae019=response.data.oldLst[i].aae019;
 				stopData[j].data.aae042=response.data.oldLst[i].aae042;
 				stopData[j].data.hz="停发";
 				j++;
 			}else{
 				onData[k]=new Ext.data.Record({});
 				onData[k].data.aaa036=response.data.oldLst[i].aaa036;
 				onData[k].data.aaa037=response.data.oldLst[i].aaa037;
 				onData[k].data.eae005=response.data.oldLst[i].eae005;
 				onData[k].data.aae041=response.data.oldLst[i].aae041;
 				onData[k].data.aae019=response.data.oldLst[i].aae019;
 				onData[k].data.aae042=response.data.oldLst[i].aae042;
 				onData[k].data.hz="在发";
 				k++;
 			}
 		}			
  	}

	griddataStore.removeAll();
  	griddataStore.add(onData);
  	griddataStore.add(stopData);

	eae003=response.data.eae003;
	aic161=response.data.aic161;
	document.all.money.value=response.data.money;
	
	 canSave=true;
}

function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
		return;
	}
function clear(){}
function compute(){
	cal();
}


function save(){}
function print(){
	if(!canSave){
		odin.alert("请先查询");
	}
 var start =parseInt(new String(document.all.start.value).substr(0,4)+new String(document.all.start.value).substr(5,2));
 
var end=document.all.end.value;
 var money=document.all.money.value;
 
	if(confirm("是否打印“工资证明单”")){		
			if(eae003==10){
				if(aic161=='11' || aic161=='12' || aic161=='13' || aic161=='10'){
					if(confirm("是否打印“离休工资证明单”")){	
							odin.billPrint("JX02010011","","RYID "+aac001 + " KSSJ " +start ,true);			
					}				
				}			
				if(confirm("是否打印“企业工资证明单”")){			
					if(end!=null && end!=''){		
						  end=parseInt(new String(document.all.end.value).substr(0,4)+ new String(document.all.end.value).substr(5,2));
						odin.billPrint("JX02010047","","RYID "+aac001 + " KSSJ " +start + " JSSJ " +end +" MONEY " +money,true);
					}else{
						odin.billPrint("JX02010017","","RYID "+aac001 + " KSSJ " +start +" MONEY " +money,true);
					}					
				}								
			}else if (eae003==13){
				if(confirm("是否打印“被征地工资证明单”")){		
					if(end==null || end==''){
						odin.billPrint("JX02010015","","RYID "+aac001 + " KSSJ " +start+" MONEY " +money,true);
					}else{
						 var end  =parseInt(new String(document.all.end.value).substr(0,4)+ new String(document.all.end.value).substr(5,2));
						odin.billPrint("JX02010049","","RYID "+aac001 + " KSSJ " +start + " JSSJ " +end +" MONEY " +money,true);
					}	
				
				}
			}else  if(eae003==16){				
				if(confirm("是否打印“农婚知青工资证明单”")){	
					if(end==null || end==''){
						odin.billPrint("JX02010016","","RYID "+aac001 + " KSSJ " + start+" MONEY " +money,true);
					}else{
						 var end  =parseInt(new String(document.all.end.value).substr(0,4)+ new String(document.all.end.value).substr(5,2));
						odin.billPrint("JX02010048","","RYID "+aac001 + " KSSJ " +start + " JSSJ " +end +" MONEY " +money,true);
					}					
				}	
			}else  if(eae003==11){
				if(confirm("是否打印“事业工资证明单”")){	
					if(end!=null && end!=''){		
						  end=parseInt(new String(document.all.end.value).substr(0,4)+ new String(document.all.end.value).substr(5,2));
						odin.billPrint("JX02010047","","RYID "+aac001 + " KSSJ " +start + " JSSJ " +end +" MONEY " +money,true);
					}else{
						odin.billPrint("JX02010017","","RYID "+aac001 + " KSSJ " +start +" MONEY " +money,true);
					}
				}
			}										
	}
	odin.reset();	
}
function print1(){
	var start =parseInt(new String(document.all.start.value).substr(0,4)+new String(document.all.start.value).substr(5,2));
	var end =parseInt(new String(document.all.end.value).substr(0,4)+new String(document.all.end.value).substr(5,2));
//	alert(eae003);
	if(eae003==11){
		odin.billPrint("JX02030132","","AAC001 " +aac001 + " AAE002b " + start + " AAE002e " + end + " EAE003 11 " ,true);
	}else  if(eae003==10){
		odin.billPrint("JX02030132","","AAC001 " +aac001 + " AAE002b " + start + " AAE002e " + end + " EAE003 10 " ,true);
	}
}
function query(){}

function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}
	
 //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2);

    }


