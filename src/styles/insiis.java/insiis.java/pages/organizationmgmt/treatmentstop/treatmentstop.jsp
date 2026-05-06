<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript">
	function changeMargin()
	{
	   document.getElementById("org").style.marginTop="0px";
	}
</script>
<script type="text/javascript" src="checkUnitInsureStub.js"></script>
<script type="text/javascript" src="treatmentstop.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<tags:ShortcutKey/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar text="盘片导入(<u>X</u>)" handler="excuteExcel" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/organizationmgmt/treatmentstop/SaveAction.do?method=save" method="post">
<table width="100%">
        <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入(盘片格式<序号> <税号> <单位名称> <暂停日期>)" >
				<table  border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
       </tr>       
</table>

<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="已选数据导出" handler="exceldaochu2"></odin:buttonForToolBar>
 			<odin:separator />
 			<odin:buttonForToolBar text="未选数据导出" handler="exceldaochu" isLast="true"></odin:buttonForToolBar>
		</odin:toolBar>
<odin:editgrid property="ab01" topBarId="myToolBar"  title="单位信息" width="780" height="350" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aab001"/>
  <odin:gridDataCol name="aaz001"/>
  <odin:gridDataCol name="aab004"/>
  <odin:gridDataCol name="aab030" />  
  <odin:gridDataCol name="aae140"/>
  <odin:gridDataCol name="aae035"/>
  <odin:gridDataCol name="aae160"/>
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="ab01"  dataIndex="check" width="30" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="40"/>
  <odin:gridColumn  header="单位编码" dataIndex="aab001" width="60" edited="false" hidden="false"/>
  <odin:gridColumn  header="单位内码" dataIndex="aaz001" width="60" edited="false" hidden="true"/>
  <odin:gridColumn  header="单位名称" dataIndex="aab004" width="140" edited="false" />
  <odin:gridColumn  header="税号"  dataIndex="aab030" width="120" edited="false"/>
  <odin:gridColumn  header="医疗险种" dataIndex="aae140" width="80" hidden="true" edited="false"/>
  <odin:gridColumn  header="暂停日期" dataIndex="aae035" width="80"  edited="true" editor='text' />
  <odin:gridColumn  header="暂停原因" dataIndex="aae160" width="110" edited="true" editor="text" />
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="500" edited="false"/>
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
		//var date=SysParam.sysdate;
		//document.all.aae035.value = date.format("Ymd");
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

