<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>购买商业保险受理</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="CommercialInsuranceAccept.js"></script>
<script type="text/javascript" src="queryAcceptInfoStub.js"></script>
<script type="text/javascript" src="getTelStub.js"></script>
<script type="text/javascript" src="getEac101ybStub.js"></script>
<script type="text/javascript" src="getAae014ybStub.js"></script>
<script type="text/javascript" src="getBankInfoStub.js"></script>
<script type="text/javascript" src="repeatStub.js"></script>
<script type="text/javascript" src="repeatUpdateStub.js"></script>
<script type="text/javascript" src="queryQualificationStub.js"></script>
</head>
<body>
<odin:base> 
<br><table><tr><td height="8"></td></tr></table>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true"  fn="queryInfo" ></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="saveInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar  />
	<odin:buttonForToolBar text="查询(<U>q</U>)" handler="queryInfo" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar text="打印(<U>q</U>)" handler="printInfo" />
	<odin:buttonForToolBar text="新增(<U>S</U>)" handler="addInfo" iconCls="iconToolBarBtnAdd"  />	    
	<odin:buttonForToolBar text="删除(<U>d</U>)" handler="deleteInfo" iconCls="iconToolBarBtnRemove"  />
	<odin:buttonForToolBar text="更新(<U>u</U>)" handler="saveInfo" iconCls="iconToolBarBtnSave" isLast="true" />
</odin:toolBar>

<tags:BasicMedDuKaInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong" />

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/commercialinsuranceaccept/SaveAction.do?method=save" method="post">
<div id="basicinfo">
 <table cellspacing="4">

 	<tr id="tr1">
 		<odin:dateEdit property="aae030" label="生效时间" format="Y-m-d" size="20" onkeydown="doTab1(this)"  onchange="time(this)"  readonly="true" />
 		<odin:dateEdit property="aae031" label="失效时间" format="Y-m-d" size="20"  readonly="true" /> 
 	</tr>

 	<tr>
 	    <odin:textEdit property="aac003s" label="购买人" size="20" required="true" />
 	    <odin:textEdit property="aae135s" label="购买人身份证号" size="20" required="true" />
        <odin:select property="aaa170" label="购买人与支出人关系" codeType="AAA170" filter=" aaa102 in('0','1','2','3','9') " required="true" size="15"/>
 	</tr>

 	<tr>
	    <odin:select property="aae128" label="保险公司" codeType="AAE128" colspan="8" onchange="getAae129" required="true" size="116"/>
 	</tr>
 	
 	<tr>
		<odin:select property="aae129" label="保险产品" codeType="AAE129" colspan="8" required="true" size="116"/>	  
 	</tr>
    
    <tr>
	    
		<odin:textEdit property="eke009" label="发票号码" required="true" size="20"/>
		<odin:textEdit property="eke010" label="发票代码" size="20" required="true"/>
 	</tr>
    
 	<tr>
	    <odin:dateEdit property="ake007" label="购买时间" format="Y-m-d" size="20" required="true" onkeydown="doTab2(this)" onchange="time1(this)"/>
		<odin:numberEdit property="aae019" label="购买金额" required="true" size="20"/>
		<odin:textEdit property="ake024" label="保险单号" size="20" required="true"/>
 	</tr>

 	<tr>
		<odin:numberEdit property="eac101" label="医保联系手机" size="20"/>
		<odin:textEdit property="aae0142" label="医保其他联系电话" size="20"/>
 	</tr>
 	<tr>
 		<odin:textarea property="aae013" label="备注" cols="113" maxlength="80" rows="3" colspan="6"/>
 	</tr>
 	<tr>
 	 <odin:hidden property="aac001" /> 	
 	 <odin:hidden property="aac004" />
 	 <odin:hidden property="aae135" />
 	 <odin:hidden property="aac003" /> 	
 	 <odin:hidden property="eac001" />
 	 <odin:hidden property="akc021" /> 	
 	 <odin:hidden property="eae020" /> 
 	 <odin:hidden property="eke100" />
 	 <odin:hidden property="yongduka"/>
 	 <odin:hidden property="ekc001"/>
 	 <odin:hidden property="aaa" value='1'/>
 	 <odin:hidden property="sfysy" />
 	 <odin:hidden property="operatename" />
 	 </tr> 	
</table>
 </div>
 
 <div id="payinfo">
 <table cellspacing="4">
 	<tr>
 		
		<odin:select property="aae145" label="支付方式" codeType="AAE145" filter=" aaa102 in('11','23')" onchange="getbank" />
		<td>
		<odin:button handler="changeBank" text="高级"></odin:button>
		</td>
 	</tr>
 	 <tr>
 		<odin:select property="eaz050" codeType="EAZ050" label="属性" editor="false" onchange="getbank2"/>
 		<odin:select property="aae008" codeType="AAE008" editor="false" label="开户银行名称" readonly="true" />
 		<odin:textEdit property="eaz049" label="异地开户银行" readonly="true"/>
 	</tr>
 	<tr>
		<odin:textEdit property="aae009" label="账户户名" readonly="true"/>
		<odin:textEdit property="aae010" label="银行帐号" readonly="true" />
	</tr>

</table>

 </div>
 
 
 <div id="info">
 <table cellspacing="4">
 	<tr>
			<odin:textEdit property="aae0052" label="绑定手机"  readonly="true"/>	  
 	</tr>

</table>

 </div>
 
 
<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox" title="业务受理信息" collapsible="true"/>
<odin:groupBoxNew contentEl="payinfo" property="mygroupBox1" title="支付信息" collapsible="true"/>
<odin:groupBoxNew contentEl="info" property="mygroupBox2" title="其他部门共享信息" collapsible="true"/>
</odin:form>

<odin:gridSelectColJs name="aaa170" codeType="AAA170" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae128" codeType="AAE128" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae129" codeType="AAE129" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz050" codeType="EAZ050" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid1" autoFill="false" title="已受理信息"  rowDbClick="doDbClick" topToolBar="false"  url="/common/pageQueryAction.do?method=query"  
                         pageSize="4" width="780" height="320" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="sfysy" />
  <odin:gridDataCol name="aae127" />
  <odin:gridDataCol name="ekc001" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="aaa170" />
  <odin:gridDataCol name="aae128" />
  <odin:gridDataCol name="aae129" />
  <odin:gridDataCol name="ake007" />
  <odin:gridDataCol name="aae019" />
  <odin:gridDataCol name="ake024" />
  <odin:gridDataCol name="aae145" />
  <odin:gridDataCol name="aae008" />
  <odin:gridDataCol name="eaz049" />
  <odin:gridDataCol name="eaz050" />
  <odin:gridDataCol name="aae009" />
  <odin:gridDataCol name="aae010"  />
  <odin:gridDataCol name="eke009" />
  <odin:gridDataCol name="aae010" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel >
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="是否已使用" dataIndex="sfysy" width="80"/>
  <odin:gridColumn  header="经办日期" dataIndex="aae127" width="70"/>
  <odin:gridColumn  header="受理单号" dataIndex="ekc001" width="80"/>
  <odin:gridColumn  header="生效时间"  dataIndex="aae030" width="70"/>
  <odin:gridColumn  header="失效时间"  dataIndex="aae031" width="70"  />
  <odin:gridColumn  header="购买人"    dataIndex="aac003" width="60"/>
  <odin:gridColumn  header="购买人身份证"  dataIndex="aae135" width="140"/>
  <odin:gridColumn  header="购买人与支出人关系" dataIndex="aaa170" codeType="aaa170" editor="select" edited="false" width="60"  />
  <odin:gridColumn  header="保险公司" dataIndex="aae128" codeType="aae128" editor="select" edited="false" width="100"/>
  <odin:gridColumn  header="保险产品" dataIndex="aae129" codeType="aae129" editor="select" edited="false" width="100"/>
  <odin:gridColumn  header="购买时间" dataIndex="ake007" width="80" />
  <odin:gridColumn  header="购买金额" dataIndex="aae019" width="60"/>
  <odin:gridColumn  header="保险单号" dataIndex="ake024" width="60"/>
  <odin:gridColumn  header="支付方式"  dataIndex="aae145" width="80" codeType="AAE145" editor="select" edited="false"/>
  <odin:gridColumn  header="开户银行名称" dataIndex="aae008" width="100" codeType="AAE008" editor="select" edited="false"/>
  <odin:gridColumn  header="异地开户银行" dataIndex="eaz049" width="100"  hidden="true"/>
  <odin:gridColumn  header="属性" dataIndex="eaz050" width="60" codeType="EAZ050" editor="select" edited="false"/>
  <odin:gridColumn  header="账户户名" dataIndex="aae009" width="80"/>
  <odin:gridColumn  header="银行帐号" dataIndex="aae010" width="80" />
  <odin:gridColumn  header="发票号码" dataIndex="eke009" width="80" />
  <odin:gridColumn  header="发票代码" dataIndex="eke010" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>

<script>
</script>	
</odin:base>
</body>
</html>
<tags:SysParam/>



