<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>打印</title>
<odin:head/>
</head>
<body>
<odin:base>
<script type="text/javascript" src="printaccount.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear"
			iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar isLast="true" text="打印(<U>S</U>)"
			handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>

   	<odin:groupBox title="查询信息">
			<table border="0" id="myform2" align="left" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aab023" label="主管部门" codeType="AAB023"    />             
			   	 <odin:select property="eab009" label="所属街道" codeType="EAB009"    />
			   	 <odin:select property="aac031" label="状态" codeType="AAC031"   value='1' />
			   </tr> 	
			   <tr>
			     <odin:textEdit property="aab001" label="单位范围" />
						<odin:textEdit label="---" property="aab002" />
						<odin:textEdit property="eac001" label="手册范围"/>
						<odin:textEdit label="---" property="eac002" />
			   </tr> 
			   <tr>
			     <odin:select property="aae140" label="险种" codeType="AAE140" filter="(aaa102 in('10','11'))"  value="10"  />             
			   		  <odin:select property="aab301" label="行政区代码" codeType="AAB301"    /> 
			   		<odin:textEdit property="aae001" label="年度" required="ture"/>
			   		<odin:textEdit label="---" property="aae002" required="ture"/>
			   		
			   </tr> 		   
			</table>
		</odin:groupBox> 



 
 </odin:base>
</body>
</html>
<tags:SysParam/> 

