<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>离休包干费节余提现审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	 
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>

<br><br>
<tags:BasicMedNewInfoForQuery onPersonSelected="checkRetrieAdminAudit" />
<script type="text/javascript" src="payForHrAndRslbVerify.js"></script>
<script type="text/javascript" src="queryStub.js"></script>

<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query" isLast="true"></odin:keyMapItem>
</odin:keyMap>

  <table width="98%" >
<tr>
  <td>
     <odin:groupBox title="输入查询条件" width="778">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		   <tr>
		  
		     <odin:select property="aaz001" label="单位编码"  codeType="AAZ001_BG"   width="160"/> 
		    <td colspan="2">
			        <table>
		   	           <tr>			       
			              <odin:dateEdit property="aae036_str" label="提现时间"    size="10"  />
			              <td nowrap>—</td>
			              <odin:dateEdit property="aae036_end"    size="10"/>
			           </tr>			
			        </table>
			     </td>  
		     		     <odin:select property="aae016"  codeType="aae016" label="审核状态"  width="160"/> 
		     <td align="left" colspan="4"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
		   </tr>
		  
		    <odin:hidden property="aac001" /> 
		     <odin:hidden property="akc021" /> 
		   
		</table>
		</odin:groupBox>
    </td>  
</tr>	
</table>   


<odin:form action="/com/insigma/siis/local/module/medicalmgmt/payforhrandrslbverify/AuditAction.do?method=audit" method="post">
   <odin:hidden property="flag" />
		<odin:gridSelectColJs name="aka030" codeType="AKA030"></odin:gridSelectColJs>	
		<odin:editgrid property="grid1" width="785" height="360" autoFill="false" title="离休包干费信息"  rowDbClick="getOpsenoInfo">
	<odin:gridJsonDataModel>
   <odin:gridDataCol name="check"/>
  
 <odin:gridDataCol name="eac001"/>
  <odin:gridDataCol name="aac003"/>

  
 <odin:gridDataCol name="aab004"/>

   <odin:gridDataCol name="elc007"/>
   <odin:gridDataCol name="aae133"/>
      <odin:gridDataCol name="aae136"/>
       <odin:gridDataCol name="opseno"/>
        <odin:gridDataCol name="test"/>
    <odin:gridDataCol name="aae001"  isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
   <odin:gridColumn  header="领取包干费" dataIndex="elc007"  edited="true"  width="70"/>
  <odin:gridColumn  header="领取人" dataIndex="aae133"    width="70"/>
     <odin:gridColumn  dataIndex="社保编码" codeType="eac001"  hidden="true" width="80"/>
   <odin:gridColumn  dataIndex="姓名" codeType="aac003"  hidden="true"  width="80"/>
     <odin:gridColumn  header="领取单位" dataIndex="aab004"  edited="true"  width="70"/>
   <odin:gridColumn  header="领取人身份证" dataIndex="aae136"    width="150"/>
    <odin:gridColumn  header="操作日志流水号" dataIndex="opseno"  hidden="true"  width="150"/>
  
       <odin:gridColumn  header="年度" dataIndex="aae001"  width="70"/>
         <odin:gridColumn  header="人员明细" dataIndex="test"   isLast="true"   width="150"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
		</odin:editgrid>
</odin:form>
		
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button property="shtg" text="审核通过" handler ="save" /></td>   
    <td width="40"><odin:button property="shbtg" text="审核不通过" handler ="update" /></td> 
   </tr>
</table> 

 
<script>
	Ext.onReady(function(){
	 
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+ mm +"-"+dd;		
		 document.all.aae036_str.value=sysdate;
		 document.all.aae036_end.value=date.getFullYear()+"-"+mm+"-"+dd;	
		 
		odin.setSelectValue("aae016","0");	
	});
</script>
</odin:base>
</body>
</html>

