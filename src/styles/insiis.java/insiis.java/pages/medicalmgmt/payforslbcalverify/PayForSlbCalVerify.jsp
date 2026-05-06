<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>离休包干费节余发放统计审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	 <odin:buttonForToolBar text="打印(<U>C</U>)" handler="print1"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<script type="text/javascript" src="PayForSlbCalVerify.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<br><br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:hidden property="aac001"/>   


<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		
		
		    <tr>	
		     <odin:textEdit property="aae001" label="年度" required="true" />
		   <odin:select  property="eke103" label="发放方式"  value='1'  codeType="EKE103"  filter=" aaa102!='0'"  />
 
		    <odin:select property="aae016" codeType="aae016" label="审核状态" required="true"  filter=" aaa102 in (1,0)" width="145"/> 			    					   		
			<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
		   </tr>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	


<odin:form action="/com/insigma/siis/local/module/medicalmgmt/payforslbcalverify/AuditAction.do?method=audit" method="post">
	<odin:hidden property="flag"/>
	<odin:editgrid property="grid1" width="768" height="360" autoFill="false" title="离休人员包干费信息"  rowDbClick="getOpsenoInfo">
	<odin:gridJsonDataModel>
   <odin:gridDataCol name="check"/>
   <odin:gridDataCol name="aac001"/>
   <odin:gridDataCol name="aac003"/>
    <odin:gridDataCol name="eac001"/>
  
   <odin:gridDataCol name="opseno"/>
  <odin:gridDataCol name="aab004"/>
  <odin:gridDataCol name="aae044"/>
    <odin:gridDataCol name="aab0041"/>

   <odin:gridDataCol name="elc007"  isLast="true" />

  
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="社保编码" dataIndex="eac001"    edited="true" editor="text"   width="70"/>
   <odin:gridColumn  header="人员编码" dataIndex="aac001"   hidden="true"  width="70"/>
    <odin:gridColumn  header="姓名" dataIndex="aac003"    width="70"/>
    
   
    <odin:gridColumn  header="操作日志流水号" dataIndex="opseno"  hidden="	true"   width="150"/>
   <odin:gridColumn  header="单位名称" dataIndex="aab004"     width="70"/>
   <odin:gridColumn  header="原单位名称"  dataIndex="aab0041"  width="130"  />
   <odin:gridColumn  header="原单位名称1"  dataIndex="aae044"  width="130"  />
   
 
  
  <odin:gridColumn  header="领取包干费" dataIndex="elc007"  edited="true" isLast="true"   width="70"/>
  
 
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
		</odin:editgrid>

		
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
</odin:form>
 
<script>
	Ext.onReady(function(){
	   var date =SysParam.sysdate	;
	      
	    document.all.aae001.value=date.format('Y');
		odin.setSelectValue("aae016","0");	
	});
</script>

</odin:base>
</body>
</html>
<tags:SysParam/>

