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
<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
<script type="text/javascript" src="medicareDzHz.js"></script>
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
    <odin:buttonForToolBar  text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
    <odin:buttonForToolBar  text="盘片导入(<u>X</u>)" handler="excuteExcel" />
	<odin:buttonForToolBar  text="保存(<u>S</u>)" iconCls="iconToolBarBtnSave" handler="save" isLast="true"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/viewyearpersonmodify/MediCaresaveAction.do?method=MediCaresave" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:textEdit property="aae079" label="到账日期"   required="true"  /> 
			     <!--     <td nowrap="nowrap"><odin:checkbox label="不使用导盘" property="impExcelFlag" onclick="changeFlag()" /></td>
			     <odin:hidden property="checkFlag" value="false"/>
			     <odin:hidden property="check" value="false"/>
			      -->
			 	</tr>	   		    		   
			</table>
		</odin:groupBox>		
     </td>
  </tr>  
      
  <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入(盘片格式<序号> <姓名> <身份证> <个人缴费金额> <划账年月>)">
				<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				       <td><input type="file" id="upfile" name="upfile" size="70"  onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
  </tr>       
</table>

<!--  pageSize="20" 
      url="/common/pageQueryAction.do?method=query" width="780" height="400" isFirstLoadData="true" -->

	<odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>	
<odin:editgrid property="ac01"  topBarId="myToolBar1" title="参保人员列表"  autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" /> 
  <odin:gridDataCol name="aae022" />   
  <odin:gridDataCol name="aae035"/> 
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall"  dataIndex="check" gridName="ac01" width="50" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50" hidden="false"/>
  <odin:gridColumn  header="人员ID" hidden="true" dataIndex="aac001" width="50" edited="false"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="100" edited="false"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="150" edited="false"/>
   <odin:gridColumn  header="个人缴费金额" dataIndex="aae022" width="100" edited="false"/>
  <odin:gridColumn  header="所属年月" dataIndex="aae035" edited="true"  editor="number"  width="100"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="400" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>



<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:hidden property="aae035" />
</odin:form>

<script>
	Ext.onReady(function(){	
	 	document.all.aae079.value=SysParam.sysdate.format('Ymd');
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

