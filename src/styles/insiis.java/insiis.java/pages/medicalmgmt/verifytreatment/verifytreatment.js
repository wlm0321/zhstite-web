function checkRetrieAdminAudit(response)
{	
	var aac001;

	aac001=response.aac001;
	document.all.aac001.value=aac001;
	var qemDTO = {};
	qemDTO.eac001=response.eac001;
	qemDTO.aac001=document.all.aac001.value;
	qemDTO.aae016=document.all.aae016.value;
	qemDTO.aka083=document.all.aka083.value
	if(document.all.aae016.value=="1"||document.all.aae016.value=="2"){
       document.all.shtg.disabled=true;
       document.all.shbtg.disabled=true;  
    }else{
       document.all.shtg.disabled=false;
       document.all.shbtg.disabled=false;
    }
	queryTreatment(qemDTO,queryTreatmentSuccess,null); 	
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
	var aac001=document.all.aac001.value;
	var aka083=document.all.aka083.value;
	var ake010_str=document.all.ake010_str.value;
	var ake010_end=document.all.ake010_end.value;
	var eac001=document.all.eac001.value;
	var qemDTO = {};
	/**qemDTO.aac003=document.all.aac003.value;
	qemDTO.aae135=document.all.aae135.value;*/
		qemDTO.aac001=document.all.aac001.value;
		qemDTO.eac001=document.all.eac001.value;
		qemDTO.aka083=document.all.aka083.value;
		qemDTO.aae016=document.all.aae016.value;
		qemDTO.aaz107=document.all.aaz107.value;
		qemDTO.ake010_str=document.all.ake010_str.value;
		qemDTO.ake010_end=document.all.ake010_end.value;
	queryTreatment(qemDTO,queryTreatmentSuccess,failfun,null); 			
  }
  function failfun(response)
  {
  	 
  
  }
function queryTreatmentSuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	
	if(response.data.length=="0"){
		alert("查询无记录");
			var grid1Store=Ext.getCmp("grid1").store;
  	grid1Store.removeAll();
	}
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.aae016=response.data[i].aae016;
		grid1Data[i].data.aaz267=response.data[i].aaz267;
		grid1Data[i].data.eac001=response.data[i].eac001;
		grid1Data[i].data.aac003=response.data[i].aac003;
		grid1Data[i].data.aac004=response.data[i].aac004;
		grid1Data[i].data.eae020=response.data[i].eae020;
		grid1Data[i].data.aae140=response.data[i].aae140;
		grid1Data[i].data.aka083=response.data[i].aka083;
		grid1Data[i].data.aae030=response.data[i].aae030;
		grid1Data[i].data.aae031=response.data[i].aae031;
		grid1Data[i].data.aae011=response.data[i].operatorname;
		grid1Data[i].data.beizhu=response.data[i].beizhu;
		grid1Data[i].data.eae0201=response.data[i].eae0201;
		grid1Data[i].data.eae0202=response.data[i].eae0202;
		grid1Data[i].data.aae036=odin.Ajax.formatDateTime(response.data[i].aae036);
	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}
function doDbClick(){
}
function save(){
	document.all.flag.value = '1';
	checkperson();
}
function update(){
	document.all.flag.value = "2";
	checkperson();
}
function checkperson(){
	var store = odin.ext.getCmp('grid1').store;
	var aac003='';
	var eae020flag='';
	var isCheck = false;
	for (i = 0; i < store.getCount(); i++) {
		var rs = store.getAt(i);
		if (rs.get('check') == true) {
			isCheck = true;
			var aka083=rs.get('aka083');
			if(aka083=='32'&&(rs.get('eae0201')=='27'||rs.get('eae0202')=='27')){
				eae020flag='27';
				aac003 += rs.get('aac003')+",";
			}
			if(aka083=='41'&&(rs.get('eae0201')=='29'||rs.get('eae0202')=='29')){
				eae020flag='29';
				aac003 += rs.get('aac003')+",";
  				odin.confirm("该人员为单统人员，请注意！选'确定'继续保存，否则选'取消'",docheck,"提示");
			}
		}
	}
	if (isCheck == false) {
		alert("请选择数据");
	}
	if(aac003!=''){
		if(eae020flag=='27'){
  			odin.confirm("以下人员:"+aac003+"为老办法人员，请注意！选'确定'继续保存，否则选'取消'",docheck,"提示");
		}
		if(eae020flag=='29'){
  			odin.confirm("以下人员:"+aac003+"为单统人员，请注意！选'确定'继续保存，否则选'取消'",docheck,"提示");
		}
	}
	else{
		aftercheck();
	}
}
function aftercheck(){
	var flag=document.all.flag.value;
	if(flag=='1'){
		document.all.shtg.disabled=true;
	}
	if(flag=='2'){
		document.all.shbtg.disabled=true;
	}
	odin.getCheckGridKeyToJsonData("grid1","grid1Data","aaz267");
	odin.submit(document.VerifyTreatmentForm,doSuccess,null);
}
function docheck(btn){
	if(btn=="ok"){
		aftercheck();
    }
    else{
    	odin.reset();
    }
}
function doSuccess(){
	document.all.shtg.disabled=false;
	document.all.shbtg.disabled=false;
  	alert("操作成功！");
  	odin.ext.getCmp('grid1').store.removeAll();
  	query();
}

function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
	
	}	
}

function getInfo(record,index){  
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
	}

