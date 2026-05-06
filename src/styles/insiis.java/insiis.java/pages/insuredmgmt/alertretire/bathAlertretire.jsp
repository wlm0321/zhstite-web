<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<script type="text/javascript" src="bathAlertretire.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>

<odin:form action="/com/insigma/siis/local/module/landlessmgmt/landlessfundcalc/BathsaveAction.do?method=bathsave" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aac050" label="变动类型" codeType="AAC050"  required="true" editor="false"    filter="(aaa102 in(08))" onchange="filterAae160()"/>  
				 <odin:select property="aae160" label="变动原因" codeType="AAE160"  required="true" editor="false" />
				 <odin:dateEdit property="aae035_str" label="截止日期"  required="true"  format="Ym"  onchange="changeTime(this)"/>
			    <odin:hidden property="aae035" />
			   </tr>
			</table>
		</odin:groupBox>		
     </td>
  </tr>
    <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入(盘片格式<序号> <姓名> <身份证>)">
				<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				       <td><input type="file" id="upfile" name="upfile" size="70"  onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
  </tr>       
</table>

<odin:editgrid property="ac01"  title="参保人员列表"  autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" />  
  <odin:gridDataCol name="eac001" />  
  <odin:gridDataCol name="aab001" />
  <odin:gridDataCol name="aab004" />  
  <odin:gridDataCol name="aaz159" type="String"/>  
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall"  dataIndex="check" gridName="ac01" width="50" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50" hidden="true"/>
  <odin:gridColumn  header="人员ID" hidden="true" dataIndex="aac001" width="50" edited="false"/>
  <odin:gridColumn  header="人员编码" hidden="false" dataIndex="eac001" width="80" edited="false"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="100" edited="false"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="150" edited="false"/>
  <odin:gridColumn  header="单位编码" dataIndex="aab001" width="80" edited="false" />	  	
  <odin:gridColumn  header="单位名称" dataIndex="aab004" width="120" edited="false"/>
   <odin:gridColumn  header="人员参保关系ID" width="120" hidden="true" dataIndex="aaz159" edited="false"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="400" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>

</odin:form>
<script>
	Ext.onReady(function(){
	odin.setSelectValue("aac050","08");
	var aae160;
	   odin.loadDataForSelectStore('aae160','AAE160',"08",null);
	   odin.setSelectValue("aae160","80");
	   time();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

