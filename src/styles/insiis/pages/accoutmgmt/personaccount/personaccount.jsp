<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>结息</title>
<odin:head/>
</head>
<body>
<odin:base>
<script type="text/javascript" src="personaccount.js"></script>
<script type="text/javascript" src="getOldAgeAccountInfoStub.js"></script>
<script type="text/javascript" src="findPersonInsureInfoStub.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear"
			iconCls="iconToolBarBtnClearall" />
				<odin:buttonForToolBar  text="查询(<U>S</U>)"
			handler="query" iconCls="iconToolBarBtnSave" />
		<odin:buttonForToolBar isLast="true" text="结息(<U>S</U>)"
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
			   		<odin:textEdit property="aae001" label="年度" />
			   		  <odin:select property="aab301" label="行政区代码" codeType="AAB301"    /> 
			   </tr> 	
			   <tr>
			    <odin:select property="eac040" label="结息方式" codeType="EAC040"  value='1'   /> 
			   </tr>	   
			</table>
		</odin:groupBox> 


<odin:editgrid property="ab01" title="单位信息" width="784" height="230"  autoFill="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aab001"/>
   <odin:gridDataCol name="aab004"/>
  <odin:gridDataCol name="count" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
   <odin:gridColumn  header="单位编码" width="120" dataIndex="aab001"  edited="false"/>
  <odin:gridColumn  header="单位名称" width="120" dataIndex="aab004"  edited="false" />
  <odin:gridColumn  header="人数" width="100" dataIndex="count"  edited="false" isLast="true"/>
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
<tags:SysParam/> 

