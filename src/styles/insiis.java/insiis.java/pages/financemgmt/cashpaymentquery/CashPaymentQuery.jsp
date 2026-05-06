<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title></title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="CashPaymentQuery.js"></script>
<script type="text/javascript" src="getCashPaymentInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>

<body>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="查询(<u>Q</u>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:ShortcutKey></tags:ShortcutKey>
<tags:BasicEmpInfo onPersonSelected="getAac001" onPersonCleared=""/>
<odin:groupBox title="单位信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
	   <tr>
           <tags:BasicCorpInfoSimple dispWidth="550" selectSuccess="getOrgInsureInfo" selectFailure="orgSearch"/>
	   </tr>
    </table>	
</odin:groupBox>
<odin:groupBox title="查询信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
		   <tr>
		     <!--  odin:select property="aaa121" label="业务类型" codeType="AAA121" filter="(aaa102='I10009' or aaa102='I10014' or aaa102='T10004' or aaa102='T10005')" maxlength="4" size="20"/-->
		     <odin:select property="aaa121" label="业务类型" data="['I10009','企业养老终止一次性支付'],['I10014','机关养老终止一次性支付'],['T1','土保一次性支付'],['T2','城乡居民一次性支付'],['T4','土地流转一次性支付']" maxlength="4" size="20"/> 
		     <td>
		        <table align="center">
		           <tr>
		              <odin:dateEdit property="begin_date" label="支付时间"  size="10" onchange="changeDate1(this)"/>
		              <td>----</td>
		              <odin:dateEdit property="end_date" size="10" onchange="changeDate2(this)"/>
		           </tr>
		        </table>
		     </td>
		     <odin:select property="aae117" editor="true" codeType="AAE117" label="支付标记" value="0"  size="20"></odin:select>   	                 
		   </tr> 		     		   
	</table>
</odin:groupBox>	
<odin:hidden property="aac001"/>
<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae145" codeType="AAE145"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae117" codeType="AAE117"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>  
  <odin:separator />
  <odin:buttonForToolBar text="打印现金支付信息" handler="billPrintData" isLast="true"></odin:buttonForToolBar>   
</odin:toolBar>
<odin:editgrid autoFill="false" topBarId="myToolBar" property="ad11list"   title="财务应付数据" width="784" height="290" >
	<odin:gridJsonDataModel id="id" root="data"
		totalProperty="totalCount" />
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="ead001" />
		<odin:gridDataCol name="aaa121" />
		<odin:gridDataCol name="aae002"  />
		<odin:gridDataCol name="aae044"  />
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="aae145"/>
		<odin:gridDataCol name="ead031" type="float" />
		<odin:gridDataCol name="aae008" />
		<odin:gridDataCol name="aae010" />
		<odin:gridDataCol name="aae009" />
		<odin:gridDataCol name="aae117" />
		<odin:gridDataCol name="aac001" />
		<odin:gridDataCol name="aaz001" />
		<odin:gridDataCol name="aae011" />
		<odin:gridDataCol name="aae036" />	
		<odin:gridDataCol name="ead184" />	
		<odin:gridDataCol name="aae136" />	
		<odin:gridDataCol name="ead185" isLast="true"/>	
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		<odin:gridColumn id="yes" header="财务应征应付ID" align="center" width="100" dataIndex="ead001"  />
		<odin:gridColumn header="人员姓名" width="80" dataIndex="aac003"  />
		<odin:gridColumn header="应付金额"  width="80" align="center" countType="sum" summaryRenderer="odin.defaultSumRender" dataIndex="ead031"  />
		<odin:gridColumn header="业务类型" editor="select" edited="false" codeType="AAA121" width="80" dataIndex="aaa121"  />
		<odin:gridColumn header="费款所属期" width="100" align="center" dataIndex="aae002" />
		<odin:gridColumn header="人员ID" width="80"  dataIndex="aac001" hidden="true" />
		<odin:gridColumn header="单位ID" width="80"  dataIndex="aaz001"  hidden="true" />
		<odin:gridColumn header="单位名称" width="140"  dataIndex="aae044" />
		<odin:gridColumn header="支付方式" width="80"  editor="select"  edited="false" codeType="AAE145" dataIndex="aae145"  />
		<odin:gridColumn header="支付开户银行" width="100" dataIndex="aae008"  />
		<odin:gridColumn header="支付帐号" width="80"  dataIndex="aae010"  />
		<odin:gridColumn header="支付帐户名称" width="100"  dataIndex="aae009"  />
		<odin:gridColumn header="支付标记" editor="select" edited="false" codeType="AAE117" width="80"  dataIndex="aae117"  />
		<odin:gridColumn header="经办人" width="80" dataIndex="aae011"   />
		<odin:gridColumn header="经办时间" width="140" dataIndex="aae036" />
		<odin:gridColumn header="业务流水号" width="150" dataIndex="ead184" />
		<odin:gridColumn header="领款人身份证号" width="150" dataIndex="aae136"/>
		<odin:gridColumn header="支付时间" width="140" dataIndex="ead185"   isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
      		data:[]   
		} 
	</odin:gridJsonData>
</odin:editgrid>	
</body>
</html>

