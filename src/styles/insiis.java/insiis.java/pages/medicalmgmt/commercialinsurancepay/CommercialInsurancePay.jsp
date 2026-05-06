<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>购买商业保险</title>
<style type="text/css">
	    .listname {
		font-family: "黑体", "宋体";
		font-size: 10px;
		font-weight: bold;
	}
	
.upper{
	text-transform: uppercase; 
}
.lower{
	text-transform:lowercase;
}
</style>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="CommercialInsurancePay.js"></script>
<script type="text/javascript" src="checkPeopleStub.js"></script>
<script type="text/javascript" src="getAcceptInfoStub.js"></script>
<script type="text/javascript" src="getAddressStub.js"></script>
<script type="text/javascript" src="queryQualificationStub.js"></script>
<script type="text/javascript" src="trialStub.js"></script>
<script>
				
     function qingKong(){
      odin.reset();
  }
</script> 

</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="试算(<U>C</U>)" handler="save"/>
	<odin:separator />
	<odin:buttonForToolBar text="结算(<U>S</U>)" handler="update"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="update"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/commercialinsurancepay/SaveAction.do?method=save" method="post">

<odin:groupBox title="购买信息">
<table>

 	<tr>
 	    <odin:textEdit property="aac003s" label="购买人" size="20" required="true" />
 	    <odin:textEdit property="aae135s" label="购买人身份证号" size="20" required="true" />
        <odin:select property="aaa170" label="购买人与支出人关系" codeType="AAA170" filter=" aaa102 in('0','1','2','3','9') " required="true" size="15"/>
 	</tr>

 	<tr>
	    <odin:select property="aae128" label="保险公司" codeType="AAE128" colspan="8" onchange="getAae129" required="true" size="112"/>
 	</tr>
 	
 	<tr>
		<odin:select property="aae129" label="保险产品" codeType="AAE129" colspan="8" required="true" size="112"/>	  
 	</tr>

   <tr>
	    
		<odin:textEdit property="eke009" label="发票号码" required="true" size="20"/>
		<odin:textEdit property="eke010" label="发票代码" size="20" required="true"/>
 	</tr>

 	<tr>
	    <odin:dateEdit property="ake007" label="购买时间" format="Y-m-d" size="20" required="true" onkeydown="doTab1(this)" onchange="time(this)"/>
		<odin:numberEdit property="aae019" label="购买金额" required="true" onchange="checkSave" size="20"/>	  
		<odin:textEdit property="ake024" label="保险单号" size="20" required="true"/>
 	</tr>
 	<tr>
		<td colspan="2">
		<table id="div_table" style="display:block">			   	 	
			<tr>
				<odin:select property="aae145" codeType="AAE145" label="支付方式" required="true" size="20" filter=" aaa102 not in ('31','51','52') " onchange="cl" />
			</tr>
		</table>
		</td>
	    <odin:textEdit property="aae006" label="相关信息"  readonly="true"  colspan="4" size="70" />	  
	    <odin:textEdit property="gww" label="<a href=javascript:openMailAddressAdmin();>高级</a>" width="-1" />    
	</tr>
 	<tr>
 		<odin:textarea property="aae013" label="备注" cols="113" maxlength="90" rows="3" colspan="6"/>
 	</tr>
</table>
</odin:groupBox>

<odin:hidden property="aaz227"/>
<odin:hidden property="aaz226"/> 
<odin:hidden property="ekc001"/>
<odin:hidden property="aae127"/>
<odin:hidden property="eke100"/>
<odin:hidden property="aae140"/>
<odin:hidden property="eae020"/>
<odin:hidden property="akc021"/>
<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="jisuan"/>
<odin:hidden property="baocun"/> 

	<div id="test1">
		<table border="0" id="myform1" align="center" width="96%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			<tr>	    
				<odin:textEdit property="aae019s" label="购买费用" readonly="true" size="18"/>
				<odin:textEdit property="aka151" label="起付标准" readonly="true" size="18"/>
				<odin:textEdit property="akb081" label="可报费用" readonly="true" size="18"/>
			</tr>
			<tr>
				<odin:textEdit property="ake036" label="历年账户" readonly="true" size="18"/>
				<odin:textEdit property="akb067" label="现金支付" readonly="true" size="18"/>
				<odin:hidden property="elc007"/>
			</tr>
		</table>
	</div>
	
	<table width="100%"><tr><td align="center">
	<odin:groupBoxNew title="计算结果" contentEl="test1" property="mygroupBox"></odin:groupBoxNew>	
	</td></tr></table>
	
</odin:form>
<script>
	Ext.onReady(function(){			
		 setTimeout(Ext.getCmp('mygroupBox').hide(),100);
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

