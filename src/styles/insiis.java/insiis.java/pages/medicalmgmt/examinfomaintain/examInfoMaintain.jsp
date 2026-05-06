<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>体检信息维护</title>
<odin:head />
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="examInfoMaintain.js"></script>
<script type="text/javascript" src="checkAae040Stub.js"></script>
<script type="text/javascript" src="getAae005dyStub.js"></script>
<script type="text/javascript" src="getAae014ybStub.js"></script>
<script type="text/javascript" src="getEac101ybStub.js"></script>
<script type="text/javascript" src="getTelToAcc001Stub.js"></script>
<body>
<odin:base>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="doSave"></odin:keyMapItem>
	<odin:keyMapItem key="U" alt="true" fn="doUpdate"></odin:keyMapItem>
	<odin:keyMapItem key="D" alt="true" fn="doDelete" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit"/>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:separator />
	<odin:buttonForToolBar  text="新增(<U>S</U>)" handler="doSave" iconCls="iconToolBarBtnSave"/>	
	<odin:separator />
	<odin:buttonForToolBar  text="修改(<U>U</U>)" handler="doUpdate" iconCls="iconToolBarBtnSave"/>	
	<odin:separator />
	<odin:buttonForToolBar  text="删除(<U>D</U>)"  handler="doDelete" iconCls="iconToolBarBtnRemove"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>

<odin:form styleId="thisForm" action="/com/insigma/siis/local/module/medicalmgmt/examinfomaintain/DoSaveAction.do?method=doSave" method="post">
<odin:groupBox title="体检信息">
<table border="0" id="mytab1" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
  <tr>
	 <odin:textEdit property="aae001" label="年度" disabled="true" size="15"/>
	 <odin:select property="aae140" label="险种" codeType="AAE140" required="true" filter="aaa102 in ('20','25')" size="15"/>
	 <odin:select property="aae040" label="体检对象" codeType="AAE040" size="15" required="true" onchange="aae040Change"/>
   </tr>
	 <odin:select property="aae050" label="年龄段" codeType="AAE050" required="true" size="15"/>
 	 <odin:select property="aae052" label="体检标准" codeType="AAE052" required="true" size="15"/>
     <odin:select property="aae053" label="是否事业中人" codeType="AAE053" required="true" size="15"/>
   <tr>
   </tr>
 <tr>
     <odin:select property="aae054" label="是否事业老人" codeType="AAE054" required="true" size="15"/>
     <odin:select property="aae055" label="是否省属单位" codeType="AAE055" required="true" size="15"/>
 </tr>
 <tr>
    <odin:textEdit colspan="8" property="aae013" label="备注"  size="65" />
 </tr>
 <tr>
	 <odin:numberEdit property="eac101" label="医保联系手机" size="21"/>
     <odin:textEdit property="aae0142" label="医保其他联系电话" size="40"/>	
  </tr>
	 <odin:hidden property="aaz326"/>
	 <odin:hidden property="aac001"/>
	 <odin:hidden property="eac001"/>
	 <odin:hidden property="aae135"/>
	 <odin:hidden property="aac003"/>
	 <odin:hidden property="aae040_old"/>
	 <odin:hidden property="flag"/>
</table>
</odin:groupBox>
<odin:groupBox title="户籍信息">
<table border="0" id="myform3" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
	 <odin:select property="aab301" label="户籍所属区县" codeType="AAB301" onchange="getEab009" size="15"/>
     <odin:select property="eab009" label="户籍所属镇街道" codeType="EAB009" onchange="getEab030" size="15"/>
     <odin:select property="eab030" label="户籍所属村社区" codeType="EAB030" size="15"/>
   </tr>
   <tr>
     <odin:textEdit colspan="9" property="aae006" label="居住地址" size="100" />
   </tr>
</table>
</odin:groupBox>
<odin:groupBox title="其他部门共享信息">
<table border="0" id="myform2" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
	 <odin:textEdit property="tel" label="绑定手机" size="21" readonly="true"/>
     <odin:textEdit property="aae005dy" label="养老待遇联系电话" size="40" readonly="true"/>	
   </tr>  
</table>
</odin:groupBox>
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
		var date=SysParam.sysdate;
	    var ym=date.format('Ym');
	    var sql=" select aae001 from aa11 where Aae041<="+ym+" and Aae042>="+ym;
        var params = {};
        params.querySQL = sql;
        params.sqlType = "SQL";
        var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
        var data = odin.ext.decode(req.responseText).data.data;  
        document.all.aae001.value =data[0].aae001;	
	});
</script>
<tags:SysParam/>
</body>
</html>

