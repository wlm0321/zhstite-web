<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>代发人员信息查询</title>
<odin:head/>
<script type="text/javascript" src="personalSelect.js"></script>
<script type="text/javascript" src="canChangeStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="查询" handler="query" isLast="true"/>
</odin:toolBar>
<tags:CivilInfo  onPersonSelected="selectquery" onPersonCleared=""/>

<odin:groupBox title="基本信息">
<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:hidden property="aac001"/>
		<odin:hidden property="aaz001"/>
		<odin:textEdit property="aac003" label="姓名" />
		<odin:textEdit property="aae135" label="身份证" />
	</tr>
	<tr>
		<odin:textEdit property="aab001" label="单位编码" />
		<odin:textEdit property="aab004" label="单位名称" colspan="6" width="400"/>
	</tr>
<!--    <tr>-->
<!--       	<odin:textEdit property="eae007" label="待遇享受开始时间" />-->
<!--		<odin:textEdit property="eae008" label="待遇享受结束时间" />-->
<!--    </tr>-->
<!--	<tr>-->
<!--       	<odin:select property="aae116" label="发放状态" codeType="AAE116" />-->
<!--		<odin:textEdit property="aae0101" label="银行账号" />-->
<!--    </tr>-->
</table>	
</odin:groupBox>


<odin:gridSelectColJs name="eae003" codeType="EAE003" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>		
 			<odin:separator /> 				
		</odin:toolBar>	
<odin:editgrid property="grid" width="786" title="代发明细" height="300" autoFill="false" url="/common/pageQueryAction.do?method=query" pageSize="20" >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aae002"/>
	  <odin:gridDataCol name="eae003"/>
	  <odin:gridDataCol name="eac046"/>
	  <odin:gridDataCol name="eic013"/>
	  <odin:gridDataCol name="aae145"/>
	  <odin:gridDataCol name="aae008"/>
	  <odin:gridDataCol name="aae010"/> 
	  <odin:gridDataCol name="aae019"/>
	  <odin:gridDataCol name="aaa037" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="业务期" width="80" hidden="false" edited="false" dataIndex="aae002" />
  	  <odin:gridColumn  header="待遇类型" width="80" hidden="false" editor="select" edited="false" dataIndex="eae003" codeType="EAE003"/>
  	  <odin:gridColumn  header="支付金额" width="80" edited="false" dataIndex="eac046" />
  	  <odin:gridColumn  header="个人账户支付额" width="100" edited="false" dataIndex="eic013" />
  	  <odin:gridColumn  header="支付方式" width="80" edited="false" editor="select" dataIndex="aae145" codeType="AAE145"/>
  	  <odin:gridColumn  header="银行行号" width="80" edited="false" editor="select" dataIndex="aae008" codeType="AAE008"/>
  	  <odin:gridColumn  header="银行账号" width="120" edited="false" dataIndex="aae010" />
  	  <odin:gridColumn  header="待遇金额" width="120" edited="false" dataIndex="aae019" />
  	  <odin:gridColumn  header="项目名称" width="120" edited="false" dataIndex="aaa037"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
		data:[]
	}
</odin:gridJsonData>	
</odin:editgrid>

</odin:base>
</body>
</html>


