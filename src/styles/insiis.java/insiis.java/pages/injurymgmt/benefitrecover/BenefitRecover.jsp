<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤待遇恢复</title>
<odin:head/>

<script type="text/javascript" src="BenefitRecover.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/injurymgmt/benefitrecover/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="eab001"/><!-- 单位编码 -->
<odin:hidden property="aae044"/><!-- 单位名称 -->
<odin:hidden property="eac061s"/><!-- 暂停年月 -->


<tags:SysParam/>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="工伤信息">
			<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
   			<tr>  
	 			<odin:dateEdit property="alc020" label="工伤发生时间" required="false" readonly="true" /> 
   				<odin:select property="ala040" label="伤残等级" required="false" codeType="ala040" readonly="true"/> 
   				<odin:select property="alc060" label="护理依赖等级" required="false" codeType="alc060" readonly="true"/>
   			</tr> 
   			</table>
		</odin:groupBox> 
	</td>
</tr>
</table>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:select property="eac060" label="恢复原因" required="true" codeType="eac060" filter="aaa105='3002'"></odin:select>
	  			<odin:dateEdit property="eac061" label="恢复年月" format="Ym" required="true" onchange="eac061Change()"/> 
   			</tr>
   			<tr>
      			<odin:textEdit property="aae013" label="备注" colspan="6" width="550"/>
   			</tr>
			</table>
		</odin:groupBox> 
	</td>
</tr>
</table>

<table width="98%" align="center" > 
<odin:editgrid property="list" title="工伤定期待遇项目" width="775" height="150">

<odin:gridDataModel>
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" />
  <odin:gridDataCol name="aae019" />
  <odin:gridDataCol name="eac062" />
  <odin:gridDataCol name="eac063" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn id="PRJNO" header="待遇项目编码" dataIndex="aaa036" width="160" />
  <odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" width="100" />  
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" width="100" /> 
  <odin:gridColumn  header="补发月数" dataIndex="eac062" width="100" /> 
  <odin:gridColumn  header="补发金额" dataIndex="eac063" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</table>

</odin:form>
</odin:base>
</body>
</html>

