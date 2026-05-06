var yongduka;

function printInfo(){
	
}
function checkRetrieAdminAudit(response){
	yongduka=response.yongduka;
	if(yongduka=='0'){
	    alert("确定不用读卡?");
    }
    var aae030=document.all.aae030.value;
    var aae031=document.all.aae031.value;
    odin.formClear(document.businessHandlingForm);
    document.all.aae013.value="";
	odin.ext.getCmp('kc01grid').store.removeAll();
	document.all.ekc001.value=0;
	document.all.ekz001.value='0';
	document.all.aac001.value=response.aac001;
    document.all.aac003.value=response.aac003;
    document.all.eac001.value=response.eac001;
    document.all.aac004.value=response.aac004;
    document.all.aae135.value=response.aae135;
	document.all.aae030.value=aae030;
	document.all.aae031.value=aae031;
	document.all.ake020.value=0;
	document.all.ake021.value=0;
	document.all.ake022.value=0;
	document.all.ake023.value=0;
	document.all.ake024.value=0;
	document.all.ake025.value=0;
	document.all.ake026.value=0;
	document.all.ake027.value=0;
    odin.setSelectValue('aae145','51');
	cl();
    if(yongduka=='0'){
    	document.all.aae030.value='';
    	document.all.aae031.value='';
   		odin.ext.getCmp('aae030').disable();
   		odin.ext.getCmp('aae031').disable();
	}
	if(yongduka=='1'){
		odin.ext.getCmp('aae030').enable();
		odin.ext.getCmp('aae031').enable();
		document.all.aae030.value=new Date().format("Y-m-d");
		var year=new Date().format("Y-m-d").substring(0,4);
		var m=Number(new Date().format("Y-m-d").substr(5,2))+1; 
		document.all.aae031.value=new Date(year,m,0).format("Y-m-d");
    }
    queryInfo();
//    var mrriDTO = {};
//		mrriDTO.aac001=document.all.aac001.value;
//		var aae030=document.all.eae007.value;
//		alert(aae030);
//    	if(aae030==''||aae030==null){
//    		aae030=new Date().format("Y-m-d");
//    	}
//  		mrriDTO.aae030=aae030;
//		var aae031=document.all.eae008.value;
//		alert(aae031);
//    	if(aae031==''||aae031==null){
//    		aae031=new Date().format("Y-m-d");
//    	}
//  		mrriDTO.aae031=aae031;
//  		mrriDTO.flag='25';
//  		
//  	var aae135 = document.all.aae135.value;	
//  	getTel(aae135,getTelSuccess,getTelFail);
//  	
//  	var aac001 = document.all.aac001.value;	
//  	getEac101yb(aac001,getEac101ybSuccess,null);
//  	getAae014yb(aac001,getAae014ybSuccess,null);
//  	
//	queryQualification(mrriDTO,queryQualificationSuccess,null);
}

function getTelSuccess(response){
	document.all.aae0052.value = response.data;
}

function getEac101ybSuccess(response){
	document.all.eac101.value = response.data;
}

function getAae014ybSuccess(response){
	document.all.aae0142.value = response.data;
}

function getTelFail(response){
	odin.showErrorMessage(response);
}

function queryQualificationSuccess(response){
	if(response.data.dqdyzt=='1'){
		if(!confirm("该人员在当前就诊时间段不享受相应医疗待遇,继续操作请点确认，否则点取消")){
			odin.reset();
			return;
		}
	}
	var person = {};
		person.aac001 = document.all.aac001.value;
		person.eae020 = document.all.eae020.value;
		var aae031=document.all.eae008.value
    	if(aae031==''||aae031==null){
    		aae031=new Date().format("Y-m-d");
    	}
		person.aae031 = aae031.toString().replace(/(-)/g,"");
	personSelected(person);
	if(response.data.yldyflag!='1'){
		if(!confirm("该人员当前时间不享受相应医疗待遇,继续操作请点确认，否则点取消")){
			odin.reset();
			return;
		}
	}
	if(response.data.kydto!=null&&response.data.kydto!=''){
		var key=response.data.kydto.key;
		var value=response.data.kydto.value;
		if(key!='9'){//白名单不用提示
			alert("该人员已列入了"+value+"，请注意");
			if(key=='5'){//黑名单人员不能报销
				document.all.aae031.value="";
			}
			return;
		}
	}
	if(response.data.blackflag=='3'){
		alert("单位为非正常户，待遇暂停");
		document.all.aae031.value="";
		return false;
	}
	document.all.akc021.value=response.data.akc021;
	document.all.eae020.value=response.data.eae020;
	queryInfo();
}
function queryQualification1(obj){
	var start1=document.all.aae031.value;
	if(controlDate(obj,start1.length)==false){
    	document.all.aae031.value="";
   	}
	var startDate=document.all.aae030.value;
	var endDate=document.all.aae031.value;
	var date=SysParam.sysdate;
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	if((endDate!="")&&(endDate>sysdate)){
		alert("不能大于今天");
		document.all.aae031.value="";
		return;
	}
	if((startDate!="")&&(endDate!="")&&(startDate>endDate)){
		alert("结束时间不能小于开始时间!");
		document.all.aae031.value="";
		return;
	}
	if(document.all.aac001.value==""){
		alert("请先选择人员!");
		return;
	}
	var mrriDTO = {};
		mrriDTO.aac001=document.all.aac001.value;
  		mrriDTO.aae030=document.all.aae030.value;
  		mrriDTO.aae031=document.all.aae031.value;
  		mrriDTO.flag=MDParam.param1;
	queryQualification(mrriDTO,queryQualificationSuccess,null);
}
/*
 * 点击 查询
 */
function queryInfo(){
	var querySQL="select k.ekc001,a.eac001,k.aae030,k.aae031,k.akc264,k.aka130,decode(k.ekz001,'1','是','否') ekz001," +
			" b.aae044,k.aaz107,a.aac003,a.aae135,a.aac004,k.aae036,k.aae004,k.aae005,k.aae006,k.aae007," +
			" k.ake020,k.ake021,k.ake022,k.ake023,k.ake024,k.ake025,k.ake026,k.ake027,k.aae145,k.eke100," +
			" (select decode(eaz050,'1',SBP_Public.f_Get_CodeView('AAE008',aae008),eaz049)||'; '||aae009||'; '||aae010 from kc54 where aac001(+)=k.aac001 and aae145='51' and eke100(+)=k.eke100) xgxx,k.aae013 " +
			" from kc01 k,ac01 a,kb01 b" +
			" where k.aac001=a.aac001 and b.aaz107=k.aaz107 and k.aae100='1'";
	var sql="";
	var aac001=document.all.aac001.value;
	if(aac001!=""&&aac001!=null){
		sql += " and k.aac001="+aac001;
	}
	querySQL += sql;
	odin.loadPageGridWithQueryParams("kc01grid",{querySQL:querySQL,sqlType:"SQL"});
}
function selectekz001(){
	if(document.all.ekz001s.checked){
		document.all.ekz001.value='1';
	}
	else{
		document.all.ekz001.value='0';
	}
}
/**
 * 新增
 */
function addInfo(){
	if(document.all.aac001.value==""||document.all.aac001.value==null){
		alert("先输入人员 请业务确认")
		return false;
	}
	if(document.all.aka130.value==""||document.all.aka130.value==null){
		alert("报销类型不能为空");
		return false;   
	}
	if(document.all.aae044.value==""||document.all.aae044.value==null){
		alert("就诊医院不能为空");
		return false;
	}
    if(yongduka=='0'){
    	document.all.aae030.value='';
    	document.all.aae031.value='';
   		odin.ext.getCmp('aae030').disable();
   		odin.ext.getCmp('aae031').disable();
	}
	document.all.ekc001.value=0;
	document.all.operatename.value="新增";
	save();
}
/*
 * 更新
 */
function saveInfo(){
	var ekc001=document.all.ekc001.value;
	if(ekc001>0){
		if(confirm(' 是否确认对受理单<'+ekc001+'>进行更新?')){
			document.all.operatename.value="更新";
		    if(yongduka=='0'){
		    	document.all.aae030.value='';
		    	document.all.aae031.value='';
		   		odin.ext.getCmp('aae030').disable();
		   		odin.ext.getCmp('aae031').disable();
			}
			save();
		}
	}
}
/**
 * 删除
 */
function deleteInfo(){
	var ekc001=document.all.ekc001.value;
	if(ekc001<=0||ekc001==''||ekc001==null){
		alert("请选择要删除的受理单！");
		return false;
	}
	else{
		if(confirm(' 是否确认删除受理单<'+ekc001+'>?')){
			document.all.operatename.value="删除";
			document.all.ekc001.value=-1*ekc001;
			save();
		}
	}
}
function save(){
//	if(document.all.ekc001.value>0){
//		var aae145=document.all.aae145.value;
//		var eke100=document.all.eke100.value;
//		if(aae145=='51'){
//			if(eke100==null||eke100==''){
//				alert('转账支付必须选择银行账号！');
//				return false;
//			}
//		}
//	}
	var eac101 = document.all.eac101.value;
	if(eac101 != null && eac101 != ""){
		if(eac101.length != 11){
			alert("医保联系手机必须是11位的，请修改");
			return false;
		}
	}

	odin.submit(document.businessHandlingForm,doSuccess,null); 
}
function doSuccess(response){
	var operatename=document.all.operatename.value;
    alert(operatename+"成功");
    if(operatename=='新增'){
		odin.billPrint("JX03010045","","ekc001 "+response.data,true);
		odin.billPrint("JX03010046","","ekc001 "+response.data,true);
    }
    odin.reset();
    
    var nowDate=new Date();
	var abc=nowDate.format("Y-m-d");
	document.all.aae030.value=abc;
	var year=abc.substring(0,4);
	var m=Number(abc.substr(5,2))+1;
	document.all.aae031.value=new Date(year,m,0).format("Y-m-d");
//    odin.setSelectValue('AAE145',aae145);
}

/**
 * 双击 表格
 */
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	document.all.ekc001.value=ds.itemAt(rowIndex).get("ekc001");
	document.all.eac001.value=ds.itemAt(rowIndex).get("eac001");
	document.all.aae135.value=ds.itemAt(rowIndex).get("aae135");
	document.all.aac003.value=ds.itemAt(rowIndex).get("aac003");
	document.all.aac004.value=ds.itemAt(rowIndex).get("aac004");
	var aae030=ds.itemAt(rowIndex).get("aae030");
	if(aae030==null||aae030==''){
		document.all.aae030.value=""	  	
	}else{	
		aae030=aae030.toString();
	   	document.all.aae030.value=aae030.substring(0,4)+"-"+aae030.substring(4,6)+"-"+aae030.substring(8,6);	
	}
	var aae031=ds.itemAt(rowIndex).get("aae031");
	if(aae031==null||aae031==''){
		document.all.aae031.value="";	 
	}else{
		aae031=aae031.toString();
	   	document.all.aae031.value=aae031.substring(0,4)+"-"+aae031.substring(4,6)+"-"+aae031.substring(8,6);	
	}
	document.all.akc264.value=ds.itemAt(rowIndex).get("akc264");
	odin.setSelectValue('aka130',ds.itemAt(rowIndex).get("aka130"));
	var ekz001s=ds.itemAt(rowIndex).get("ekz001");
	if(ekz001s=='是'){
		document.all.ekz001s.checked=true;
		document.all.ekz001.value='1';
	}
	else{
		document.all.ekz001s.checked=false;
		document.all.ekz001.value='0';
	}
	document.all.aae044.value=ds.itemAt(rowIndex).get("aae044");	
	document.all.aaz107.value=ds.itemAt(rowIndex).get("aaz107");
	odin.setSelectValue('akb020',ds.itemAt(rowIndex).get("aae044"));
	var aae004=ds.itemAt(rowIndex).get("aae004");
	if(aae004!=''&&aae004!=null){
		document.all.aae004.value=aae004;
	}
	else{
		document.all.aae004.value='';
	}
	var aae005=ds.itemAt(rowIndex).get("aae005");
	if(aae005!=''&&aae005!=null){
		document.all.aae005.value=aae005;
	}
	else{
		document.all.aae005.value='';
	}
//	var aae006=ds.itemAt(rowIndex).get("aae006");
//	if(aae006!=''&&aae006!=null){
//		document.all.aae006.value=aae006;
//	}
//	else{
//		document.all.aae006.value='';
//	}
//	var aae007=ds.itemAt(rowIndex).get("aae007");
//	if(aae007!=''&&aae007!=null){
//		document.all.aae007.value=aae007;
//	}
//	else{
//		document.all.aae007.value='';
//	}
	document.all.ake020.value=ds.itemAt(rowIndex).get("ake020");
	document.all.ake021.value=ds.itemAt(rowIndex).get("ake021");
	document.all.ake022.value=ds.itemAt(rowIndex).get("ake022");
	document.all.ake023.value=ds.itemAt(rowIndex).get("ake023");
	document.all.ake024.value=ds.itemAt(rowIndex).get("ake024");
	document.all.ake025.value=ds.itemAt(rowIndex).get("ake025");
	document.all.ake026.value=ds.itemAt(rowIndex).get("ake026");
	document.all.ake027.value=ds.itemAt(rowIndex).get("ake027");
	var eke100=ds.itemAt(rowIndex).get("eke100");
	if(eke100!=null&&eke100!=''&&eke100>0){
		document.all.eke100.value=eke100;
	}
	odin.setSelectValue('aae145',ds.itemAt(rowIndex).get("aae145"));
	var xgxx=ds.itemAt(rowIndex).get("xgxx");
	if(xgxx!=''&&xgxx!=null){
		document.all.xgxx.value=xgxx;
	}
	else{
		document.all.xgxx.value='';
	}
	var aae013=ds.itemAt(rowIndex).get("aae013");
	if(aae013!=''&&aae013!=null){
		document.all.aae013.value=aae013;
	}
	else{
		document.all.aae013.value='';
	}
}
/*
 * 医院高级选择框
 */
function openHospitalInfoCommonQuery(){
    var aac001=document.all.aac001.value;
    var aka130=null;
    var aae031=document.all.aae031.value;
    var aae030=document.all.aae030.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?a="+aac001+"&b="+aka130+"&d="+aae031+"&e="+aae030+"&k=1" ,null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
	if(rs){
		document.all.aae044.value=rs.aae044;
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("akb020",rs.aae044);
	}	
}
function getInfo1(record,index){		
	document.all.aae044.value=record.get('value');
	document.all.aaz107.value=record.get('key');
	odin.setSelectValue("akb020",record.get('value'));
}
	
/**
 * 银行账户选择
 */
function openMailAddressAdmin(){
	var type=MDParam.param1;
	var aac001=document.all.aac001.value;
	if(document.all.aae145.value!='51'){
		alert("只有财政零余额转账支付才需要选择银行账号");
		return;
	}
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/mailaddressadmin/mailaddressadmin.jsp?aac001="+aac001+"&&type="+type,null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
	if(rs){
		if(rs.eac015){// 邮寄
			if(document.all.aae145.value=='12'){
				document.all.aae006.value=rs.eac015+"; "+rs.eac016+"; "+rs.eac014;
			}
		}
		if(rs.aae009){// 银行账号
			if(document.all.aae145.value=='51'){
				document.all.xgxx.value=rs.eaz049+"; "+rs.aae009+"; "+rs.aae010;
			}
		}
		document.all.eke100.value=rs.eke100;
	}
	else{
		document.all.eke100.value="";	
		document.all.xgxx.value="";	
	}
}

function cl(){
	document.all.xgxx.value="";
	document.all.eke100.value="";
	var aae145=document.all.aae145.value;
	if(aae145=='51'){
		var dto={};
			dto.aac001=document.all.aac001.value;
			dto.aae145=aae145;
		getAddress(dto,su,null);
	}
}
function su(response ){
	if(response.data.aae006!=null&&response.data.aae006!=""  ){
		document.all.xgxx.value=response.data.aae006;
		document.all.eke100.value=response.data.eke100;
	}
	else{
		document.all.xgxx.value="";
	}
}
/**
 * 时间控制 
 */
function doTab1(obj){
	if(window.event.keyCode == "0x09"){
		time(obj);		
	}
}
//function time(obj){	 
//	var start1=document.all.aae030.value;
//	if(controlDate(obj,start1.length)==false){
//		document.all.aae030.value="";
//	}
//	var startDate=document.all.aae030.value;
//	var date=SysParam.sysdate;
//	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
//	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
//	var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
//	if((startDate!="")&&(startDate>sysdate)){
//		alert("不能大于今天!");
//		document.all.aae030.value=sysdate;			
//	}   	 
//	var year=document.all.aae030.value.substring(0,4);
//	var m=Number(document.all.aae030.value.substr(5,2))+1; 
//	document.all.aae031.value=new Date(year,m,0).format("Y-m-d");
//}
function doTab3(obj){
	if(window.event.keyCode == "0x09"){
		time3(obj);		
	}
}
function time3(obj){	 
	var startDate=document.all.eae007.value;
	var endDate=document.all.eae008.value;
	if(controlDate(obj,endDate.length)==false){
		document.all.eae008.value="";
	}
	
	var date=SysParam.sysdate;
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	if((startDate!="")&&(endDate!="")&&(startDate>endDate)){
		alert("结束时间不能小于开始时间!");
		document.all.eae008.value="";
	} 
	if(startDate=="" || startDate== null){
		 alert('请先输入开始时间');
		  document.all.eae008.value="";
		 return;
	}	 
	   var mrriDTO = {};
		mrriDTO.aac001=document.all.aac001.value;
		var aae030=document.all.eae007.value;
    	if(aae030==''||aae030==null){
    		aae030=new Date().format("Y-m-d");
    	}
  		mrriDTO.aae030=aae030;
		var aae031=document.all.eae008.value;
    	if(aae031==''||aae031==null){
    		aae031=new Date().format("Y-m-d");
    	}
  		mrriDTO.aae031=aae031;
  		mrriDTO.flag=MDParam.param1;
  		
  	var aae135 = document.all.aae135.value;	
  	getTel(aae135,getTelSuccess,getTelFail);
  	
  	var aac001 = document.all.aac001.value;	
  	getEac101yb(aac001,getEac101ybSuccess,null);
  	getAae014yb(aac001,getAae014ybSuccess,null);
	queryQualification(mrriDTO,queryQualificationSuccess,null);
	
	var aae031 = document.all.eae008.value.replace(/(-)/g,""); 
	if(aae031 !=''||aae031!=null){
	var sql=" select count(1) num from kc58 where  aac001 ='"+aac001+"' and aae030 < "+aae031+"  And Nvl(aae031,999999999) >= "+aae031+"";
    var params = {};
    params.querySQL = sql;
    params.sqlType = "SQL";
    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
    var data = odin.ext.decode(req.responseText).data.data; 
	if(data!=null&&data.length>0 && data[0].num == 1){
    	alert("发票结束时间大于死亡日期！");
    	return;
	}
	}
	
	
}

//function change(obj){
//	document.all.eae008.value="";  
//    }
    
function doTab1(obj){
    if(window.event.keyCode == "0x09"){
      time(obj);
    }
     }
     
  function time(obj){   
    var start1=document.all.eae007.value;
    if(controlDate(obj,start1.length)==false){
          document.all.eae007.value="";
         }
      document.all.eae008.value="";  
       var startDate=document.all.eae007.value;
       var date=SysParam.sysdate;
       var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
       var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
       var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
       if((startDate!="")&&(startDate>sysdate)){
      alert("不能大于今天!");
      document.all.eae007.value="";
    }
  }
  
  function doTab(obj){
    if(window.event.keyCode == "0x09"){
      time3(obj);
    }
  }
    
function clear(){
	odin.reset();
}

function costList(costlist,params,record,rowIndex){
	var row= rowIndex;
	var ekc001=record.data.ekc001;
	var fla='打印';
	if(ekc001==null){
		fla="";
	}
    return "<a href='javascript:showDetail("+ekc001+")'>"+fla+"</a>";
}

function showDetail(ekc001){
	odin.billPrint("JX03010045","","ekc001 "+ekc001,true);
	odin.billPrint("JX03010046","","ekc001 "+ekc001,true);
}

function printInfo(printInfo,params,record,rowIndex){
	var row= rowIndex;
	var ekc001=record.data.ekc001;
	var fla='申请单';
	if(ekc001==null){
		fla="";
	}
    return "<a href='javascript:printsqd("+ekc001+")'>"+fla+"</a>";
}

function printsqd(ekc001){
	odin.billPrint("JX03010206","","ekc001 "+ekc001,true);
}



    
function queryaaz308(){
          var aae146=document.all.aae146.value;
          if(aae146!=null&&aae146!=""){
          var sql=" select aaz308 from bx_19002 where  aae146='"+aae146+"'";
          var params = {};
            params.querySQL = sql;
            params.sqlType = "SQL";
            var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
            var data = odin.ext.decode(req.responseText).data.data; 
        	if(data!=null&&data.length>0){
            	document.all.aaz308_bx19002.value=data[0].aaz308;	
            	getsbaae008();	 
    		}else{
    			alert("该快递单号未查询到快递信息");
    			document.all.aae146.value="";
    		} 
    	 
         }
}

function getsbaae008(){
          var aaz308=document.all.aaz308_bx19002.value;
          var sql=" Select SBP_Public.f_Get_CodeView('AAE008',Decode(Aae149,'01','1000','02','2020','03','3000','04','4000','05','6000','06','5000',Aae149))||'; '||Aae151||'; '||Aae150 aae008 From  Bx_19002 a Where a.aaz308="+aaz308;
          var params = {};
            params.querySQL = sql;
            params.sqlType = "SQL";
            var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
            var data = odin.ext.decode(req.responseText).data.data;  
            document.all.xgxx.value =data[0].aae008;
         }

function checkaka130(){
	      var aac001 = document.all.aac001.value;
          var aka130 = document.all.aka130.value;
          var aae030 = document.all.eae007.value.replace(/(-)/g,""); 
          var aae031 = document.all.eae008.value.replace(/(-)/g,""); 
          var akc264 = document.all.akc264.value;
          
          if(aac001=="" || aac001== null){
		     alert('请先输入人员信息'); 
		     odin.setSelectValue('aka130',"");
		     return;
	       }
	       if(aae030=="" || aae030== null){
		     alert('开始时间不能为空'); 
		     odin.setSelectValue('aka130',"");
		     return;
	       }
	       if(aae031=="" || aae031== null){
		     alert('结束时间不能为空'); 
		     odin.setSelectValue('aka130',"");
		     return;
	       } 	
	       var sql=" select count(1) num from v_aa10 where  aaa100 ='AKA130' and aaa102 like '1%' and aaa102 = '"+aka130+"'";
           var params = {};
            params.querySQL = sql;
            params.sqlType = "SQL";
            var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
            var data = odin.ext.decode(req.responseText).data.data; 
        	if(data!=null&&data.length>0 && data[0].num == 1){
            	if(akc264=="" || akc264== null){
		          alert('医疗费用总额不能为空'); 
		          odin.setSelectValue('aka130',"");
		          return;
            	}
            	var sql=" select count(1) num from kc25 where aka077 = '0' and aae140 in ('20','25') and aka130 like '1%' " +
          		" and  aac001 ='"+aac001+"' and aae030 = "+aae030+" and aae031 = "+aae031+" and akc264 = "+akc264+"";
                var params = {};
	            params.querySQL = sql;
	            params.sqlType = "SQL";
	            var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	            var data = odin.ext.decode(req.responseText).data.data; 
	        	if(data!=null&&data.length>0 && data[0].num == 1){
	            	alert('已存在相同结算记录');
//	            	odin.setSelectValue('aka130',"");
	            	return;
	    		}  
	       }else{
    			var sql=" select count(1) num from kc25 where aka077 = '0' and aae140 in ('20','25') and aka130 like '2%' " +
          		" and  aac001 ='"+aac001+"' and aae030 = "+aae030+" and aae031 = "+aae031+"";
                var params = {};
	            params.querySQL = sql;
	            params.sqlType = "SQL";
	            var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	            var data = odin.ext.decode(req.responseText).data.data; 
	        	if(data!=null&&data.length>0 && data[0].num == 1){
	            	alert('已存在相同结算记录');
//	            	odin.setSelectValue('aka130',"");
	            	return;
	    		}
    		} 	 
}

