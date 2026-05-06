function checkRetrieAdminAudit(response)
{	
	var aac001;
	aac001=response.aac001;
	document.all.aac001.value=aac001;
}
function startDate(obj){
	var start1=document.all.ake010str.value;
	if(controlDate(obj,start1.length)==false){
    	document.all.ake010str.value="";
   	}
	var start=document.all.ake010str.value;
	var date=new Date();
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	if(start>sysdate){
		alert("不能大于当前日期!");
		document.all.ake010str.value=sysdate;
		}
	var startDate=document.all.ake010str.value; 		
}
function endDate(obj){
	var start1=document.all.ake010end.value;
	if(controlDate(obj,start1.length)==false){
    	document.all.ake010end.value="";
   	}
	var startTime=document.all.ake010str.value;
	var end=document.all.ake010end.value;
	var newdate=new Date();
	var m=newdate.getMonth()+1;m=(m <10?"0"+m:m);
	var d=newdate.getDate();d=(d <10?"0"+d:d);
	var systime=newdate.getFullYear()+"-"+m+"-"+d;
	if(end>systime){
		alert("不能大于当前日期!");
		document.all.ake010end.value=systime;
		}
	if((end!="")&&(startTime>end)){
		alert("终止时间不能小于开始时间!");
		document.all.ake010end.value="";
		}
	var endDate=document.all.ake010end.value;
}
function query(){
	if(document.all.aae016.value==""){
       alert("复核状态不能为空");
       return false;   
    }
	odin.ext.getCmp('grid1').store.removeAll();
//	var aac001=document.all.aac001.value;
//	var ake010str=document.all.ake010str.value;
//	var ake010end=document.all.ake010end.value;
//	var qemDTO = {};
//	qemDTO.aae135=document.all.aae135.value;
//	qemDTO.aac001=document.all.aac001.value;
//	qemDTO.aae016=document.all.aae016.value;
//	qemDTO.ake010str=document.all.ake010str.value;
//	qemDTO.ake010end=document.all.ake010end.value;
//	queryTreatment(qemDTO,queryTreatmentSuccess,null); 		
    var querySQL="select 'false' \"check\",a.ekz033,a.aae016,a.aae001,a.aac001,b.eac001,b.aac003,b.aae135,b.aac004,a.ekz044,a.aae011,a.aae036 from Kct2 a,Ac01 b where 1=1 and a.aac001=b.aac001";	
    if (document.all.aae135.value) {
		querySQL = querySQL + " and b.aae135 = '" + document.all.aae135.value + "'";
	}
	if (document.all.aac003.value) {
		querySQL = querySQL + " and b.aac003 = '" + document.all.aac003.value + "'";
	}
  	if (document.all.eac001.value) {
		querySQL = querySQL + " and b.eac001 = '" + document.all.eac001.value + "'";
	}
	if (document.all.aac001.value) {
		querySQL = querySQL + " and b.aac001 = '" + document.all.aac001.value + "'";
	}
	if (document.all.aac001.value) {
		querySQL = querySQL + " and b.aac001 = '" + document.all.aac001.value + "'";
	}
  	if (document.all.ake010str.value) {
  		var ake010str = document.all.ake010str.value;
  		ake010str = ake010str.replace(/(-)/g,"")
		querySQL = querySQL + " and to_char(a.aae036,'yyyymmdd') <= '" + ake010str + "'";
	}
	if (document.all.ake010end.value) {
  		var ake010end = document.all.ake010end.value;
  		ake010end = ake010end.replace(/(-)/g,"")
		querySQL = querySQL + " and to_char(a.aae036,'yyyymmdd') <= '" + ake010end + "'";
	}
	querySQL = querySQL + " and a.aae016 = '"+document.all.aae016.value+"'";
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
  }
 function queryTreatmentSuccess(response){
 	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.ekz033=(response.data[i])[0];
		grid1Data[i].data.aae016=(response.data[i])[1];
		grid1Data[i].data.aae001=(response.data[i])[2];
		grid1Data[i].data.aac001=(response.data[i])[3];
		grid1Data[i].data.eac001=(response.data[i])[4];
		grid1Data[i].data.aac003=(response.data[i])[5];
		grid1Data[i].data.aae135=(response.data[i])[6];
		grid1Data[i].data.aac004=(response.data[i])[7]; 
		grid1Data[i].data.ekz044=(response.data[i])[8]; 
		grid1Data[i].data.aae011=(response.data[i])[9]; 
		grid1Data[i].data.aae036=odin.Ajax.formatDateTime((response.data[i])[10]); 
	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
 }
 function save(){
 	document.all.flag.value='1'
 	odin.getCheckGridToJsonData("grid1");
	odin.submit(document.AllocateExamAuditForm,saveSuccess,null);
 }
 function saveSuccess(){
 	alert("保存成功！");
 }

