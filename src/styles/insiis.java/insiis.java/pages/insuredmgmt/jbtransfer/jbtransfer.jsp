<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
 
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<script type="text/javascript" src='jbtransfer.js'></script>
<script type="text/javascript" src='getAaz159Stub.js'></script>
<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
</script>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td> 
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonState" onPersonCleared=""/>


<odin:form action="/com/insigma/siis/local/module/insuredmgmt/jbtransfer/SaveAction.do?method=save" >
<table width="100%" >  
<tr>
	<td>
		<odin:groupBox title="转入信息"> 

		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			  
			   <tr>
						<tags:BasicCorpInfoSimple selectSuccess="setInfo2" dispWidth="280" selectFailure="orgSearch" />
						<td></td>
				</tr>
			   
			   <tr>	
			   	<odin:dateEdit property="aae080"  label="基金到账日期" required="true"/> 
			   	<odin:textEdit property="aic102"  label="转移总额" />  
			    <odin:textEdit property="aae013"  label="备注" />
			     <odin:hidden property="aac001"/>
			     <odin:hidden property="aac003"/>
			     <odin:hidden property="eac001"/>
			     <odin:hidden property="aaz159"/>
			     <odin:hidden property="aae135"/>
			     <odin:hidden property="aaz001a"/>	
			     <odin:hidden property="saveDate"/>		     
			   </tr>
			   			
		  </table>
		</odin:groupBox>                 		
	</td>	
</tr>
</table>
<odin:toolBar property="btnToolBar">
	<odin:textForToolBar text="缴费工资档案(年份从小到大一行一行增加)" />
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="增加" handler="doAdd" />
	<odin:buttonForToolBar text="减少" handler="doCancel" isLast="true" />
</odin:toolBar>
<odin:editgrid property="accountin" width="784" height="320" topBarId="btnToolBar" autoFill="false"  afteredit="changes">
			<odin:gridJsonDataModel>
			    <odin:gridDataCol name="aae001" />
			    <odin:gridDataCol name="aae180" />
				<odin:gridDataCol name="grjf" />
				<odin:gridDataCol name="jtbz" />
				<odin:gridDataCol name="zfbt" />
				<odin:gridDataCol name="lx" />
				<odin:gridDataCol name="lje" />
				<odin:gridDataCol name="aae013" />
				<odin:gridDataCol name="aae079" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="年份" width="100" dataIndex="aae001" maxLength="6" edited="true" editor="number" renderer="gridEdit" selectOnFocus="true"/>
				<odin:gridColumn header="缴费基数" width="80" dataIndex="aae180" edited="true" editor="number" selectOnFocus="true" />
				<odin:gridColumn header="个人缴费" width="80" dataIndex="grjf" edited="true" editor="number" selectOnFocus="true" />
				<odin:gridColumn header="集体补助" width="80" dataIndex="jtbz" edited="true" editor="number"  selectOnFocus="true"/>
				<odin:gridColumn header="政府补贴" width="80" dataIndex="zfbt" selectOnFocus="true" edited="true" editor="number" />
				<odin:gridColumn header="利息" width="80" dataIndex="lx"selectOnFocus="true" edited="true" editor="number" />
				<odin:gridColumn header="至本年末个人账户累计储存额" width="120" dataIndex="lje" selectOnFocus="true" edited="true" editor="number" />
				<odin:gridColumn header="备注" width="80" dataIndex="aae013"  selectOnFocus="true" edited="true" editor="text" />
				<odin:gridColumn header="到账日期" width="80" dataIndex="aae079" editor="text" edited="true"  isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			        data:[]
			    }
			</odin:gridJsonData>
</odin:editgrid>

</odin:form>
</odin:base>

<script>
	Ext.onReady(function(){
		
	    }	
	});
</script> 


</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

