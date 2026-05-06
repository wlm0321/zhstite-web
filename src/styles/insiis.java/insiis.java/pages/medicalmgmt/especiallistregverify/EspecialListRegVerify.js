function checkRetrieAdminAudit(response)
{	
	var aac001;
	aac001=response.aac001;
	document.all.aac001.value=aac001;
}
function startDate(obj){
	var start1=document.all.ake010_str.value;
	if(controlDate(obj,start1.length)==false){
    	document.all.ake010_str.value="";
   	}
	var start=document.all.ake010_str.value;
	var date=new Date();
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	if(start>sysdate){
		alert("不能大于当前日期!");
		document.all.ake010_str.value=sysdate;
		}
	var startDate=document.all.ake010_str.value; 		
}
function endDate(obj){
	var start1=document.all.ake010_end.value;
	if(controlDate(obj,start1.length)==false){
    	document.all.ake010_end.value="";
   	}
	var startTime=document.all.ake010_str.value;
	var end=document.all.ake010_end.value;
	var newdate=new Date();
	var m=newdate.getMonth()+1;m=(m <10?"0"+m:m);
	var d=newdate.getDate();d=(d <10?"0"+d:d);
	var systime=newdate.getFullYear()+"-"+m+"-"+d;
	if(end>systime){
		alert("不能大于当前日期!");
		document.all.ake010_end.value=systime;
		}
	if((end!="")&&(startTime>end)){
		alert("终止时间不能小于开始时间!");
		document.all.ake010_end.value="";
		}
	var endDate=document.all.ake010_end.value;
}
function query(){
  
	if(document.all.aae016.value==""){
       alert("复核状态不能为空");
       return false;   
    }
 
   
  	 if(document.all.aae016.value=="1"||document.all.aae016.value=="2"){
       document.all.shtg.disabled=true;
       document.all.shbtg.disabled=true; 
    }else{
       document.all.shtg.disabled=false;
       document.all.shbtg.disabled=false;
    }
    
	odin.ext.getCmp('grid1').store.removeAll();
//	var aac001=document.all.aac001.value;
//var aka083=document.all.aka083.value;
//
	var ake010_str=document.all.ake010_str.value;
	var ake010_end=document.all.ake010_end.value;
	
	var qemDTO = {};
//	qemDTO.aac003=document.all.aac003.value;
//	qemDTO.aae135=document.all.aae135.value;
//	qemDTO.aac001=document.all.aac001.value;
//	qemDTO.eac001=document.all.eac001.value;
//	qemDTO.aka083=document.all.aka083.value;
	qemDTO.aae016=document.all.aae016.value;
	qemDTO.aaz107=document.all.aaz107.value;
	qemDTO.ake010_str=document.all.ake010_str.value;
	qemDTO.ake010_end=document.all.ake010_end.value;

	queryTreatment(qemDTO,queryTreatmentSuccess,null); 			
  }
function queryTreatmentSuccess(response){
	
	
	var grid1Store=Ext.getCmp("grid1").store;
	
	var grid1Data=new Array(response.data.length);

	for(var i=0;i<response.data.length;i++){
		
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.aaz267=(response.data[i]).aaz267;
		grid1Data[i].data.eac001=(response.data[i]).eac001;
		grid1Data[i].data.aac003=(response.data[i]).aac003;
		
		grid1Data[i].data.aae044=(response.data[i]).aaz107;
		grid1Data[i].data.akc030=(response.data[i]).akc030;
		grid1Data[i].data.eke072=(response.data[i]).eke072;
		grid1Data[i].data.aka121=(response.data[i]).aka121;
		grid1Data[i].data.aka120=(response.data[i]).aka120;
		
		grid1Data[i].data.ake001=(response.data[i]).ake001;
		grid1Data[i].data.ake002=(response.data[i]).ake002;
		grid1Data[i].data.akc226=(response.data[i]).akc226;
		grid1Data[i].data.eke066=(response.data[i]).eke066;
		grid1Data[i].data.aae127=(response.data[i]).aae127;
		grid1Data[i].data.ake006=(response.data[i]).ake006;
		grid1Data[i].data.ake005=(response.data[i]).ake005;
		grid1Data[i].data.ake001=(response.data[i]).ake001;
	  
	 
	}  		

	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}
function doDbClick(){
}
function save(){
	document.all.flag.value = '1';
	var store = odin.ext.getCmp('grid1').store;
	var isCheck = false;
	
	for (i = 0; i < store.getCount(); i++) {
		var rs = store.getAt(i);
	
		if (rs.get('check') == true) {
			isCheck = true;
		}
	}
	if (isCheck == false) {
		alert("请选择数据");
	} else {
		
//		odin.getGridJsonData("grid1");
		odin.getGridJsonData("grid1");
		
		odin.submit(document.all.EspecialListRegVerifyForm, doSuccess, null);
	}
	document.all.shtg.disabled=true;
}
function doSuccess(){
	document.all.shtg.disabled=false;
  	alert("复核通过！");
  	query();
}
function update(){
	document.all.flag.value = "2";
	var store = odin.ext.getCmp('grid1').store;
	var isCheck = false;
	for (i = 0; i < store.getCount(); i++) {
		var rs = store.getAt(i);
		if (rs.get('check') == true) {
			isCheck = true;
		}
	}
	if (isCheck == false) {
		alert("请选择数据");
	} else {
	
		odin.getGridJsonData("grid1");
		
		odin.submit(document.all.EspecialListRegVerifyForm, doSuccess1, null);
	}
	document.all.shbtg.disabled = true;
}
function doSuccess1() {
	alert("审核不通过");
	document.all.shbtg.disabled = false;
	query();
}


function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
		
	}	
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
	}

