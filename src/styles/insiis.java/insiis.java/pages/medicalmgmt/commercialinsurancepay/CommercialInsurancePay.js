
var yongduka;

function checkRetrieAdminAudit(response){
	odin.formClear(document.ComInsPayForm);
	
	var aac001=response.aac001;
	var aac003=response.aac003;
	document.all.aac001.value=response.aac001;
	document.all.aac003.value=response.aac003;
	
	if(yongduka=='0'){
		alert("确定不用读卡？");
	}
	
	var mrriDTO = {};
	mrriDTO.aac001=document.all.aac001.value;
	mrriDTO.aae030=new Date().format("Y-m-d");
	mrriDTO.aae031=new Date().format("Y-m-d");
	mrriDTO.flag='0';
	queryQualification(mrriDTO,queryQualificationSuccess,null);
	
	getAcceptInfo(aac001,getAcceptInfoSuccess,null);
	
}

function queryQualificationSuccess(response){
	if(response.data.dqdyzt=='1'){
		if(!confirm("该人员在当前时间不享受医疗待遇,继续操作请点确认，否则点取消")){
			odin.reset();
			return;
		}
	}
	var person = {};
	person.aac001 = document.all.aac001.value;
	person.eae020 = document.all.eae020.value;
	var	aae031=new Date().format("Y-m-d");
	person.aae031 = aae031.toString().replace(/(-)/g,"");
	personSelected(person);
	if(response.data.yldyflag!='1'){
		if(!confirm("该人员当前时间不享受职工医保待遇,继续操作请点确认，否则点取消")){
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
//				document.all.aae031.value="";
			}
			return;
		}
	}
	if(response.data.blackflag=='3'){
		alert("该人员所在单位为非正常户，不能报销");
		document.all.aae031.value="";
		return false;
	}
	document.all.akc021.value=response.data.akc021;
	document.all.eae020.value=response.data.eae020;
}

function getAcceptInfoSuccess(response){
	if(response.data.length <= 0){
		alert("该人员不存在未使用的业务受理，请先做购买商业保险受理模块");
		return false;
	} else {
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/commercialinsurancepay/AcceptInfoSelect.jsp",response.data,"help:no;status:no;dialogWidth:36;dialogHeight:23");
		if(rs){
			document.all.ekc001.value =rs.ekc001;
			document.all.aae127.value =rs.aae127;
			document.all.aac003s.value =rs.aac003;
			document.all.aae135s.value =rs.aae135;
			odin.setSelectValue("aaa170",rs.aaa170);
			odin.setSelectValue("aae128",rs.aae128);
			odin.setSelectValue("aae129",rs.aae129);
			document.all.ake007.value =rs.ake007;
			document.all.aae019.value =rs.aae019;
			document.all.ake024.value =rs.ake024;
			document.all.eke100.value =rs.eke100;
			odin.setSelectValue("aae145",rs.aae145);
			document.all.aae006.value =rs.xgxx;
			document.all.aae013.value =rs.aae013;
			document.all.eke009.value =rs.eke009;
			document.all.eke010.value =rs.eke010;
			
		}
	}
	var aac001=document.all.aac001.value;
	checkPeople(aac001,checkPeopleSuccess,null);
}

function checkPeopleSuccess(response){
	if(response.data.queryList.length>0){
		 if(!confirm("该人员有未结算的数据！"+"\n"+"执行修改点 “确定”")){
      		return;
    	}
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/commercialinsurancepay/ReimburseSelect.jsp",response.data.queryList,"help:no;status:no;dialogWidth:36;dialogHeight:23");
		if(rs){
			document.all.aaz227.value=rs.aaz227;
			document.all.aaz226.value=rs.aaz226;
			document.all.aae140.value=rs.aae140;
			document.all.eae020.value=rs.eae020;
			document.all.aac003s.value=rs.aac003;
			document.all.aae135s.value=rs.aae135;
			document.all.eae020.value=rs.eae020;
			odin.setSelectValue("aaa170",rs.aaa170);
			odin.setSelectValue("aae128",rs.aae128);
			odin.setSelectValue("aae129",rs.aae129);
			document.all.ake007.value =rs.ake007;
			document.all.aae019.value =rs.aae019;
			document.all.ake024.value =rs.ake024;
			document.all.eke100.value =rs.eke100;
			odin.setSelectValue("aae145",rs.aae145);
			document.all.aae006.value =rs.xgxx;
			if(rs.aae013 != null){
				document.all.aae013.value =rs.aae013;
			}
			document.all.aae019s.value =rs.aae019;
			document.all.aka151.value =rs.aka151;
			document.all.akb081.value =rs.akb081;
			document.all.ake036.value =rs.ake036;
			document.all.elc007.value =rs.elc007;
			document.all.akb067.value =rs.akb067;
		}
    }
}

function getAae129(){
	odin.setSelectValue("aae129","");
	var aae128= document.all.aae128.value;
	odin.loadDataForSelectStore('aae129','AAE129',aae128,null,true);
}

/**
 * 时间控制 
 */
function doTab1(obj){
		if(window.event.keyCode == "0x09"){
			time(obj);		
		}
}
function time(obj){
	   var ake007=document.all.ake007.value;
	   var date=SysParam.sysdate;
	   var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	   var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	   var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	   if((ake007!="")&&(ake007>sysdate)){
			alert("不能大于今天!");
			document.all.ake007.value=sysdate;			
		}
}

function checkSave(){
	document.all.jisuan.value = 0;
}

function cl(){
	document.all.aae006.value="";
	document.all.eke100.value="";
	var aae145=document.all.aae145.value;
	if(aae145=='51'||aae145=='11'){
		var dto={};
			dto.aac001=document.all.aac001.value;
			dto.aae145="'11','51'";
		getAddress(dto,su,null);
	}
}

function su(response ){
	if(response.data.aae006!=null&&response.data.aae006!=""  ){
		document.all.aae006.value=response.data.aae006;
		document.all.eke100.value=response.data.eke100;
	}
	else{
		document.all.aae006.value="";
	}
}

function openMailAddressAdmin(){
	if(unchange=='1')	{
		return;
	}
	var type='';
	if(MDParam.param1=='25'){
		type='25';
	}
	var aac001=document.all.aac001.value;
	if(document.all.aae145.value!='51'&&document.all.aae145.value!='11'&&document.all.aae145.value!='12'){
		if(MDParam.param1=='25'){
			alert("只有财政零额转账支付才需要选择银行账号");
			return;
		}
		else{
			alert("只有转账支付或邮寄才需要选择相关信息");
			return;
		}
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
			if(document.all.aae145.value=='11'){
				document.all.aae006.value=rs.aae009+"; "+rs.aae010;
			}
			else{
				document.all.aae006.value=rs.eaz049+"; "+rs.aae009+"; "+rs.aae010;
			}
			document.all.eke100.value=rs.eke100;
		}
	}
	else{
		document.all.eke100.value="";	
		document.all.aae006.value="";	
	}
}

function save(){
		if(document.all.aae145.value!='21'&&document.all.eae020.value!='25'){
  			if(document.all.aae006.value==""||document.all.aae006.value==null){
	  	    	alert("该发放方式需要维护基本信息！");
	  	      	return ;   
	  	   	}
  		}
  	    if(document.all.aac003s.value==""){
	  		alert("购买人不能为空");
	  	    return false;   
	  	} 
	  	if(document.all.aae135s.value==""){
	  		alert("购买人身份证号不能为空");
	  	    return false;   
	  	}
	  	if(document.all.aaa170.value==""){
	  	    alert("购买人与支出人关系不能为空");
	  	    return false;   
	  	}
	  	if(document.all.aae128.value==""){
	  	    alert("保险公司不能为空");
	  	    return false;   
	  	}
	  	if(document.all.aae129.value==""){
	  	    alert("保险产品不能为空");
	  	    return false;   
	  	}
	  	if(document.all.ake007.value==""){
	  	    alert("购买时间不能为空");
	  	    return false;   
	  	}
	  	if(document.all.aae019.value==""){
	  	    alert("购买金额不能为空");
	  	    return false;
	  	}
	  	if(document.all.ake024.value==""){
	  	    alert("保险单号不能为空");
	  	    return false;   
	  	}
	  	
		var mygroupBox = Ext.getCmp('mygroupBox');
		mygroupBox.show();
		var cipDTO={};
		cipDTO.aac001=document.all.aac001.value;
		cipDTO.aaz227=document.all.aaz227.value;
		cipDTO.ekc001=document.all.ekc001.value;
		cipDTO.aae145=document.all.aae145.value;
		cipDTO.eke100=document.all.eke100.value;
		cipDTO.aac003=document.all.aac003s.value;
		cipDTO.aae135=document.all.aae135s.value;
		cipDTO.akc021=document.all.akc021.value;
		cipDTO.aaa170=document.all.aaa170.value;
		cipDTO.aae128=document.all.aae128.value;
		cipDTO.aae129=document.all.aae129.value;
		cipDTO.ake007=document.all.ake007.value.replace(/(-)/g,"");
		cipDTO.aae019=document.all.aae019.value;
		cipDTO.ake024=document.all.ake024.value;
		cipDTO.aae013=document.all.aae013.value;
        cipDTO.eke009=document.all.eke009.value;
        cipDTO.eke010=document.all.eke010.value;
        
		trial(cipDTO,doSuccess,doFail); 	
	 
	}

	function doSuccess(response){
		var aka151 = 0;
		var akb081 = 0;
		var ake036 = 0;
		var elc007 = 0;
		var akb067 = 0;
  		document.all.aaz227.value=response.data.aaz227;
  		document.all.aaz226.value=response.data.aaz226;	
  		findAcountInfoSuccess(response);
  		alert("试算完成");
  		document.all.jisuan.value = 1;
  	}
  	
  	function doFail(response){
  		odin.showErrorMessage(response);
  		odin.reset();
  	}
  	
  	function findAcountInfoSuccess(response){
	
		var aae019 = 0;
		var aka151 = 0;
		var akb081 = 0;
		var ake036 = 0;
		var elc007 = 0;
		var akb067 = 0;
		for(var i=0;i<response.data.kd15List.length;i++){
  			aae019 = aae019 +response.data.kd15List[i].aae019;
  			aka151 = aka151 +response.data.kd15List[i].aka151;
			akb081 = akb081 +response.data.kd15List[i].akb081;
		  	ake036 = ake036+response.data.kd15List[i].ake036;
		  	elc007 = elc007+response.data.kd15List[i].elc007;
		  	akb067 = akb067+response.data.kd15List[i].akb067;
  		}
  		document.all.aae019s.value= aae019;
  		document.all.aka151.value = aka151;
  		document.all.akb081.value = akb081; 
		document.all.ake036.value = ake036;
		document.all.elc007.value = elc007;
		document.all.akb067.value = akb067;
	}
	
	function update(){
		if(document.all.baocun.value == 1 ){
			alert("不能重复结算");
			return;
		} 	
		if(document.all.jisuan.value != 1 ){
			alert("请先进行试算");
			return;
		}
	    odin.submit(document.ComInsPayForm,doSuccess1,null);  
	}

	function doSuccess1(response){
		alert("结算成功");
		document.all.baocun.value = 1;
		odin.billPrint("JX03010070", "", " aaz226 " + response.data.aaz226, true);
	    odin.reset();
	}




