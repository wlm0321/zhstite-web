<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>支付信息导入</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<script type="text/javascript" src="BatchInput.js"></script>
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
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/financemgmt/batchinput/SaveAction.do?method=save" method="post">
                   
   <odin:groupBox title="导入条件">
   <table>
   	<tr>
  		<odin:select property="balanceproject"  required="true" label="指标项目代码" filter="aaa102 like '%##%'" codeType="BALANCEPROJECT"/>
  		<odin:select property="aaa121" label="业务类型" required="true" codeType="AAA121" filter="aaa102 in ('K10030','CH0001')"/>
  		<odin:select property="paymenttype" label="支付类型" data="['0202','授权支付'],['0201','直接支付']" required="true"></odin:select>
  	</tr>
   </table>
   </odin:groupBox> 
   
<table width="100%">
        <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入">
				<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td>
				       <odin:panel title="盘片格式和代码查询" property="panel0" contentEl="div0" collapsible="true" collapsed="false" frame="true" />
				     </td>
				   </tr>
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
       </tr>       
</table>
<div id="div0">
	<label id="ppgs1" style="font-size:12px;color:blue;"><b>盘片格式:</b><br></label>
	<label id="ppgs11" style="font-size:12px;color:blue;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<序号><开户名><银行账号><开户银行名称><金额><摘要></label>
</div>
<odin:editgrid property="adf7" topBarId="myToolBar1"  title="导入信息列表" width="780" height="350" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aae009"/>
  <odin:gridDataCol name="aae010"/>
  <odin:gridDataCol name="aae008"/>
  <odin:gridDataCol name="money"/>
  <odin:gridDataCol name="remark" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="adf7"  dataIndex="check" width="30" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="45"/>
  <odin:gridColumn  header="开户名" dataIndex="aae009" width="80" edited="false" />
  <odin:gridColumn  header="银行账号" dataIndex="aae010" width="80" edited="false" />
  <odin:gridColumn  header="开户银行名称" dataIndex="aae008" width="80" edited="false" />
  <odin:gridColumn  header="金额" dataIndex="money" width="80" edited="false" />
  <odin:gridColumn  header="摘要" dataIndex="remark" isLast="true" width="500" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>

