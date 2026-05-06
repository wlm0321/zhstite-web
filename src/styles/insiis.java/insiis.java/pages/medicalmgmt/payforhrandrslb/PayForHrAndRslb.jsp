<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>离休包干费节余提现</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="payForHrAndRslb.js"></script>
<script type="text/javascript" src="isAppGraStub.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="calcNormStub.js"></script>
<script type="text/javascript" src="queryItemStub.js"></script>
<script>
	function doprint(){
	}
	
</script>
</head>
<body>
<odin:base>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/payforhrandrslb/SaveAction.do?method=save" method="post">
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
 <odin:hidden property="aac001" />
 <odin:hidden property="akc021" />
  <odin:hidden property="eae020" />
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="保存(<U>S</U>)"  handler="doSave" iconCls="iconToolBarBtnSave"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>

  
<table width="98%" >
<tr>
  <td>
     <odin:groupBox title="输入查询条件" width="778">
			<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		   <tr>
		   <odin:textEdit property="aae001" label="年度" required="true"  maxlength="4"   />
		     <odin:select property="aaz001" label="单位编码"  codeType="AAZ001_BG" width="160"/> 
		     <td align="left" colspan="4"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
		   </tr>
		<tr> </tr>
		</table>
		</odin:groupBox>
    </td>  
</tr>	
</table>


<odin:gridSelectColJs name="akc021" codeType="akc021"></odin:gridSelectColJs>
<odin:hidden property="grid1Data" />
<odin:grid property="grid1" autoFill="false"    title="离休提现信息" counting="true" grouping="true" groupCol="费用分组" width="778"   height="320">
<odin:gridJsonDataModel>
   <odin:gridDataCol name="check"/>
   <odin:gridDataCol name="eac001"/>
   <odin:gridDataCol name="aac001"/>
   <odin:gridDataCol name="aac003"/>
    <odin:gridDataCol name="aab004"/>
   
   
      <odin:gridDataCol name="elc007"   />
      
      
  <odin:gridDataCol name="费用分组" isLast="true"  />
</odin:gridJsonDataModel>
<odin:gridColumnModel>  
<odin:gridRowNumColumn />
<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"    edited="true"/>
    <odin:gridColumn  header="人员编码" dataIndex="eac001"    width="70"/>
    <odin:gridColumn  header="姓名" dataIndex="aac003"    width="70"/>
  <odin:gridColumn  header="aac001" dataIndex="aac001"   hidden="true"  width="70"/>
   <odin:gridColumn  header="单位名称" dataIndex="aab004"     width="70"/>
    
  <odin:gridColumn  header="领取包干费" dataIndex="elc007"  edited="true"  width="70"/>
 
 

  <odin:gridColumn hidden="true" dataIndex="费用分组" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/payforhrandrslb/SaveAction.java?method=save" method="post">
<odin:groupBox title="详细信息" >
<table width="98%" >
	<tr>	
     <odin:hidden property="eac001" />	
 
    
    
     <odin:textEdit property="hjje" label="合计领取包干费" readonly="true" size="21"/>	
      <odin:textEdit property="hjrs" label="合计人数" readonly="true" size="21"/>		        
   </tr>
   <tr> 
   	 <odin:textEdit property="aae133" label="领取人"   size="21"/>		
   	 <odin:textEdit property="aae136" label="领取人身份证"  size="21"/>				     		     
   </tr>
 
</table>
</odin:groupBox>
</odin:form>

<script type="text/javascript">

Ext.onReady(function(){
	    var date =SysParam.sysdate	;
	      
	    document.all.aae001.value=date.format('Y');
	    
	   
	});

</script>


</odin:form>

</odin:base>
</body>
</html> 


<tags:SysParam/>


