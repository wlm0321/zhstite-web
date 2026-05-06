<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="CollectAmountAlter.js"></script>
<script type="text/javascript" src="getOrgInsureInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/organizationmgmt/collectamountalter/SaveAction.do?method=save"
		method="post">
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<br>
<br>
<odin:groupBox title="单位信息">
	<table width="97%" border="0" cellpadding="0" cellspacing="0">
		<tr>
			<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" selectFailure="orgSearch" dispWidth="520"/>
			<odin:hidden property="aab019"/>
	   </tr>
    </table>	
</odin:groupBox>
<odin:groupBox title="变动信息">
	<table width="97%" border="0" cellpadding="0" cellspacing="0">
		<tr>
          <odin:dateEdit property="aae035" label="变动日期"  onchange="changeTime(this)" />
          <odin:textEdit property="eab023" label="核定人数"  onchange="changeEab023()"/>
          <td width="30%"></td>
	   </tr>
    </table>	
</odin:groupBox>
<odin:gridSelectColJs name="aae140" codeType="aae140"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="aab033"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab453" codeType="aab453"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>

<odin:editgrid property="ab02" title="险种信息" width="784" height="280" autoFill="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aaz289" />
			<odin:gridDataCol name="aab453" />
			<odin:gridDataCol name="aab051" /> 
			<odin:gridDataCol name="eab023" /> 
			<odin:gridDataCol name="aaz040" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="选择" width="50" dataIndex="check" editor="checkbox" edited="true" />
			<odin:gridColumn id="yes" header="险种类型" width="120" dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
			<odin:gridColumn header="征收方式" width="200" dataIndex="aab033" codeType="AAB033" editor="select" edited="false" />
			<odin:gridColumn header="征收费率" width="200" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false" />
			<odin:gridColumn header="缴费周期" width="100" dataIndex="aab453" codeType="AAB453" editor="select" edited="false" />
			<odin:gridColumn header="核定人数" width="80" dataIndex="eab023" editor="text" edited="true" />
			<odin:gridColumn header="单位参保情况ID" width="100" hidden="true" dataIndex="aaz040" edited="false" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
        </odin:gridJsonData>
</odin:editgrid>
</odin:form>
</odin:base>
<script>
    Ext.onReady(function(){
        var aae035=SysParam.sysdate;
        document.all.aae035.value=aae035.format('Y-m-d');
    });
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>


