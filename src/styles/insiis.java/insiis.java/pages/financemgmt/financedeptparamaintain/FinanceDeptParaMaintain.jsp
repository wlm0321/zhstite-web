<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>财务部门核算规则参数</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="FinanceDeptParaMaintain.js"></script>
<script type="text/javascript" src="getFinanceDeptParaStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/financemgmt/financedeptparamaintain/SaveAction.do?method=save" method="post">
	<div id="btnToolBarDiv" style="height:0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar  text="查询" handler="get"/>
		<odin:buttonForToolBar  text="新增" handler="add"/>
		<odin:buttonForToolBar isLast="true" text="保存"  handler="save"/>
	</odin:toolBar>
	<odin:groupBox title="财务部门核算参数维护">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:hidden property="ead174" value="0"/>
				<odin:select property="ead005" label="账套编码" codeType="EAD005" required="true"></odin:select>
				<odin:textEdit property="ead146" label="部门核算编码" required="true"></odin:textEdit>
				<odin:textEdit property="ead175" label="编码名称" required="true"></odin:textEdit>
			</tr>
			<tr>
  				<odin:textIconEdit property="dis_aaa121" size="80" readonly="true" label="业务类型" required="false" colspan="4" iconClick="openaaa121"></odin:textIconEdit>
  				<odin:hidden property="aaa121" />	
			</tr>
			<tr>
  				<odin:textIconEdit property="dis_aab019" size="80" readonly="true" label="单位性质" required="false" colspan="4" iconClick="openaab019"></odin:textIconEdit>
  				<odin:hidden property="aab019" />
			</tr>
			<tr>
				<odin:textIconEdit property="dis_aab020" size="80" readonly="true" label="经济类型" required="false" colspan="4" iconClick="openaab020"></odin:textIconEdit>
  				<odin:hidden property="aab020" />			
			</tr>
  			<tr>
  				<odin:textIconEdit property="dis_eab009" size="80" readonly="true" label="所属乡镇" required="false" colspan="4" iconClick="openeab009"></odin:textIconEdit>
  				<odin:hidden property="eab009" />
  			</tr>
  			<tr>
				<odin:textIconEdit property="dis_aaa157" size="80" readonly="true" label="基金款项" required="false" colspan="4" iconClick="openaaa157"></odin:textIconEdit>
				<odin:hidden property="aaa157" />
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="ead005" codeType="EAD005"></odin:gridSelectColJs>	
	<odin:grid property="ad24" width="780" height="300" rowDbClick="doubleclick" title="财务部门核算规则参数信息列表------请双击编辑信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="ead174"></odin:gridDataCol>
			<odin:gridDataCol name="ead005"></odin:gridDataCol>
			<odin:gridDataCol name="ead146"></odin:gridDataCol>
			<odin:gridDataCol name="ead175"></odin:gridDataCol>
			<odin:gridDataCol name="aaa121_s"></odin:gridDataCol>
			<odin:gridDataCol name="aaa121"></odin:gridDataCol>
			<odin:gridDataCol name="aab019"></odin:gridDataCol>
			<odin:gridDataCol name="aab019_s"></odin:gridDataCol>
			<odin:gridDataCol name="aab020"></odin:gridDataCol>
			<odin:gridDataCol name="aab020_s"></odin:gridDataCol>
			<odin:gridDataCol name="eab009_s"></odin:gridDataCol>
			<odin:gridDataCol name="eab009"></odin:gridDataCol>
			<odin:gridDataCol name="aaa157_s"></odin:gridDataCol>
			<odin:gridDataCol name="aaa157" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="ead174" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead005" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead146" width="120" header="部门核算编码"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead175" width="120" header="编码名称"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa121_s" width="120" header="业务类型名称"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa121" width="120" header="业务类型" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aab019_s" width="100" header="单位性质名称"></odin:gridColumn>
			<odin:gridColumn dataIndex="aab019" width="100" header="单位性质" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aab020_s" width="100" header="经济性质名称"></odin:gridColumn>
			<odin:gridColumn dataIndex="aab020" width="100" header="经济性质" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eab009_s" width="100" header="所属乡镇名称"></odin:gridColumn>
			<odin:gridColumn dataIndex="eab009" width="100" header="所属乡镇" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa157_s" width="100" header="基金款项名称"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa157" width="100" header="基金款项" hidden="true" isLast="true"></odin:gridColumn>	
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
</odin:form>
</odin:base>
</body>
</html>

