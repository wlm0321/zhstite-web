<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保转出</title>
<odin:MDParam></odin:MDParam>
<odin:head/>

</head>
<script type="text/javascript" src="DBaccoutAlertStub.js"></script>
<script type="text/javascript" src="OldAccountCalculateStub.js"></script>

<script type="text/javascript" src="checkPersonOldAgeInsureStateStub.js"></script>
<script type="text/javascript" src="checkPersonIsOldageTransferOrNotStub.js"></script>

<script type="text/javascript" src="getAccounttcbfStub.js"></script>
<script type="text/javascript" src="getAccountBalanceacCrualStub.js"></script>
<script type="text/javascript" src="getOldAgePayBaseInfoStub.js"></script>
<script type="text/javascript" src="getTransinformationStub.js"></script>
<script type="text/javascript" src="getSIInfoStub.js"></script>

<script type="text/javascript" src="subturnsout.js"></script>
<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
</script>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonState" />

<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/subturnsout/SaveAction.do?method=save">
<table width="100%" >     
<tr>
	<td>
		<odin:groupBox title="转出信息"> 
		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			     <odin:textEdit property="aac077"  required="true"  label="对方社保机构名称" maxlength="130" />
			     <odin:textEdit property="aac076"   label="对方社保机构地址" maxlength="130" />	
			      <odin:textEdit property="aac079"  label="对方邮编" maxlength="6" onchange="getSIMsg()"/>	     
			   </tr>
			   <tr>
			     <odin:textEdit property="eac073"  label="对方开户名" required="true"  maxlength="100"/>
                 <odin:textEdit property="aac080"  label="对方开户银行名称" required="true" />
                 <odin:textEdit property="aac078"  label="对方银行帐号" required="true"  maxlength="80" />
			   </tr>	   			   			   		  	
			   <tr>		
			    <odin:select property="aae141" label="转出险种"    codeType="AAE140" editor="false"   required="true"  filter="aaa102=12" value='12'  onchange="returnChenk" />		     
			     <odin:textEdit property="aae004"  label="收件人" maxlength="25"/>
			     <odin:textEdit property="aae013"  label="备注" maxlength="100"/>
			     <odin:hidden property="aac001"/>
			     <odin:hidden property="aac003"/>
			     <odin:hidden property="eac001"/>
			     <odin:hidden property="aaz001"/>
			     <odin:hidden property="aaz159"/>
			     <odin:hidden property="aae140"/>
			      <odin:hidden property="eac165"/>
			   </tr>
		  </table>
		</odin:groupBox> 	
	    <odin:groupBox title="账户信息"> 
	      <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0"> 
		       <tr>	
		       	 <odin:textEdit property="lateryearmoney"  label="转移个人账户总额(A=A1+A2+A3)"  readonly="true"/>	
               </tr>			   			   	 	   
		  </table>	 	    	    
	    </odin:groupBox>                  		
	</td>	
</tr>
</table>
<odin:toolBar property="btnToolBar">
	<odin:textForToolBar text="缴费记账信息" />
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="增加" handler="doAdd" />
	<odin:buttonForToolBar text="减少" handler="doCancel" isLast="true" />
</odin:toolBar>
<odin:editgrid property="accountout"  width="784" height="320" topBarId="btnToolBar" autoFill="false"url="/common/pageQueryAction.do?method=query"  afteredit="changes">
<odin:gridJsonDataModel>
    <odin:gridDataCol name="aae001" />
	<odin:gridDataCol name="grjf" />
	<odin:gridDataCol name="jtbz" />
	<odin:gridDataCol name="zfbt" />
	<odin:gridDataCol name="lx" />
	<odin:gridDataCol name="cxe" />
	<odin:gridDataCol name="bz" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	<odin:gridRowNumColumn />
	<odin:gridColumn header="年份" width="80" dataIndex="aae001" maxLength="6" edited="false" editor="number" renderer="gridEdit" selectOnFocus="true"/>
	<odin:gridColumn header="个人缴费" width="80" dataIndex="grjf" edited="false" editor="number" renderer="gridEdit" selectOnFocus="true" />
	<odin:gridColumn header="集体补助" width="80" dataIndex="jtbz" edited="false" editor="number" renderer="gridEdit" selectOnFocus="true" hidden="true"/>
	<odin:gridColumn header="政府补贴" width="80" dataIndex="zfbt" edited="false" editor="number" renderer="gridEdit" selectOnFocus="true"  />
	<odin:gridColumn header="利息" width="80" dataIndex="lx" renderer="gridEdit" selectOnFocus="true" edited="false" editor="number" />
	<odin:gridColumn header="至本年末个人账户累计储存额" width="180" dataIndex="cxe" renderer="gridEdit" selectOnFocus="true" edited="false" editor="number" />
	<odin:gridColumn header="备注" width="120" dataIndex="bz" renderer="gridEdit" selectOnFocus="true" edited="false" editor="number"  isLast="true" />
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
<tags:SysParam/>
<tags:SysCalControl/>

