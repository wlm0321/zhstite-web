<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>离休配偶医疗补助统计模块</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
 
<script type="text/javascript" src="lxpoRescue.js"></script>
<script type="text/javascript" src="getlxpoInfoStub.js"></script>
</head>
<body>
<odin:base> 

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="生成数据(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/lxporescue/SaveAction.do?method=save" method="post">
<odin:groupBox title="输入查询条件">
<table border="0" id="table1" align="center" width="100%" cellpadding="0" cellspacing="0">
	<tr>
 		<odin:select property="eke084" codeType="EKE084" label="发放方式" filter="aaa102 in('1')" value="1" disabled="false" size="16" />
		<tags:BasicPeopleInfoSimple inputWidth="130" />
 		<odin:select property="lx" label="类别" data="['1','政调企'],['2','企业军转干部'],['3','离休配偶']" value="3" disabled="false" size="10" />
	</tr>
	<tr>
		<odin:numberEdit property="aae036time" label="结算年度" size="15" required="true" onchange="changend()"/>
		<td><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
	</tr>
</table>
</odin:groupBox>
<odin:hidden property="aae036bg"/>
<odin:hidden property="aae036ed"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="aae016"/>
<odin:hidden property="eke054"/>
 
<odin:gridSelectColJs name="aae016" codeType="AAE016"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab302" codeType="AAB302"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac175" codeType="EAC175"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac176" codeType="EAC176"></odin:gridSelectColJs>
<odin:editgrid property="grid" autoFill="false" width="784" height="420" sm="row" title="待审核列表">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="jbsj" />
		<odin:gridDataCol name="aaz216" />
		<odin:gridDataCol name="aae016" />
		<odin:gridDataCol name="aac001" />
		<odin:gridDataCol name="aac003" />
		<odin:gridDataCol name="eac001" />
	    <odin:gridDataCol name="aae135" />
	    <odin:gridDataCol name="ekb065" />
		<odin:gridDataCol name="eke032" />
	    <odin:gridDataCol name="lx" />
	    <odin:gridDataCol name="aab004" />
	    <odin:gridDataCol name="aaz001" />
	    <odin:gridDataCol name="aae036" />
	    <odin:gridDataCol name="aae011" />
		<odin:gridDataCol name="aae013" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
		<odin:gridRowNumColumn />
		  <odin:gridColumn header="经办时间" dataIndex="jbsj" width="100"/>
		  <odin:gridColumn header="人员待遇ID" dataIndex="aaz216" hidden="true" />
		  <odin:gridColumn header="审核状态" dataIndex="aae016" editor="select" hidden="true" width="100"/>
		  <odin:gridColumn header="人员ID" dataIndex="aac001" hidden="true" />
		  <odin:gridColumn header="姓名" dataIndex="aac003"  width="80"/>
		  <odin:gridColumn header="社保编码" dataIndex="eac001" editor="text" edited="true" width="80"/>
		  <odin:gridColumn header="身份证" dataIndex="aae135" editor="text" edited="true" width="135"/>
		  <odin:gridColumn header="自负金额" dataIndex="ekb065" width="100"/>
		  <odin:gridColumn header="救助金额" dataIndex="eke032" width="100"/>
		  <odin:gridColumn header="类别" dataIndex="lx" width="100"/>
		  <odin:gridColumn header="参保单位" dataIndex="aab004" width="150"/>
		  <odin:gridColumn header="单位ID" dataIndex="aaz001" hidden="true" width="100"/>
		  <odin:gridColumn header="申报时间" dataIndex="aae036" width="100" hidden = "true"/>
		  <odin:gridColumn header="经办人" dataIndex="aae011"  width="100"/>
		  <odin:gridColumn header="备注" dataIndex="aae013" width="100" isLast="true" editor="text" edited = "true"/>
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
		var date=SysParam.sysdate;
		var time=(date.getFullYear()-1);
		document.all.aae036time.value=time;
		document.all.eke054.value=time;
		var bg=	time + "-01" + "-01";
		var ed=	time + "-12" + "-31";
		document.all.aae036bg.value=bg;	
		document.all.aae036ed.value=ed;
		document.all.aae016.value='0';
		document.all.aac001.value=0;
		//alert(document.all.eke054.value);
		document.getElementById("time").style.display="none";
	});
</script>
</body>
</html>
<tags:SysParam/>

