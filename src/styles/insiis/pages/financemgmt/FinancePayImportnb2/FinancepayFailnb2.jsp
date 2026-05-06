<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>支付导入</title>
<odin:head/>
<script type="text/javascript" src="FinancepayFailnb2.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = com.insigma.siis.local.util.DateUtil.dateToNormalString(com.insigma.siis.local.util.DateUtil.addDays(s.getSysdate(),-1));
%>
<odin:base>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/financemgmt/financepayfailnb2/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="失败确认(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
				<tr>			
					<odin:dateEdit property="ead185" format="Ymd" label="支付日期" value="<%=date%>" required="true"></odin:dateEdit>
					<odin:textEdit property="num" label="导入条数"></odin:textEdit>
					<odin:numberEdit property="total" label="导入金额" decimalPrecision="2"></odin:numberEdit>
				</tr>
</table>
<table width="100%" align="center" >  			
				<tr valign="top">			
				   <td>
						<odin:groupBox title="帐号导入(盘片格式<账号><开户行><金额><凭证编号><收款人><业务日期> )">
						<table border="0"      align="center" width="100%"  cellpadding="0" cellspacing="0"  id="aaaaa">
						   <tr>
						     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
						   </tr>			    		   
						</table>
						</odin:groupBox>
				   </td>
				</tr> 	
			<odin:hidden property="gridvouno"/>	      
</table>
<odin:tab id="tab" width="100%"   height='500'  width="780" >			   		
			<odin:editgrid property="list" title="列表" width="770" height="440" autoFill="false" sm="row">
				<odin:gridJsonDataModel>
					<odin:gridDataCol name="receaccname" /> 
				    <odin:gridDataCol name="recebanknodename"/>
					<odin:gridDataCol name="recebankacc"/>	
					<odin:gridDataCol name="money"/>
					<odin:gridDataCol name="vouno" /> 
					<odin:gridDataCol name="transdate" isLast="true"/> 
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="收款人" dataIndex="receaccname" width="100"/>
					<odin:gridColumn  header="开户行"  dataIndex="recebanknodename" width="100"/>
					<odin:gridColumn  header="账号"  dataIndex="recebankacc" width="200" />
			  		<odin:gridColumn  header="金额"  dataIndex="money" width="80"/>
			  		<odin:gridColumn  header="凭证编号" dataIndex="vouno" width="120"/>
			  		<odin:gridColumn  header="日期" dataIndex="transdate" width="100" isLast="true" />
				</odin:gridColumnModel>
				<odin:gridJsonData>
					{
			        	data:[]       
			    	}
				</odin:gridJsonData>		
			</odin:editgrid>
</odin:tab>
<iframe id="downloadURL" height="0" width="0" src=""></iframe>

</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

