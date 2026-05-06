<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保结算单</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<script type="text/javascript" src="printstatement.js"></script>
<script type="text/javascript" src="printaStub.js"></script>

<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:form action="/com/insigma/siis/local/module/codingstandard/printstatement/SaveAction.do?method=save" method="post">
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:hidden property="aac001"/>
		
		   <odin:tabLayOut />
		    <tr>	 
	 	<odin:dateEdit property="ake010_1"  label="开始时间" onkeydown="doTab(this)" onblur="doTime(this)" required="true" size="21" />
	 	<odin:dateEdit property="ake010_2"  label="结束时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="21"/>
	 	<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query1" /></td>			  
			
			</tr> 			    					   		
			 
			 
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>


<odin:editgrid property="grid" title="业务查询条件" width="784" height="400" topBarId="myToolBar1" bbarId="pagetoolbar" pageSize="100" autoFill="false" url="/common/pageQueryAction.do?method=query" >
<odin:gridJsonDataModel>

 	  <odin:gridDataCol name="aaa"/>
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aac004"/>
  <odin:gridDataCol name="aaa029"/>
  <odin:gridDataCol name="aae135"/>
  <odin:gridDataCol name="aaz216"/>
  <odin:gridDataCol name="aka130"/>
  <odin:gridDataCol name="akc194"/>
  <odin:gridDataCol name="ake010"/>
  <odin:gridDataCol name="akc264"/>
  <odin:gridDataCol name="elc007" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  
 <odin:gridColumn  header="操作"  width="80" dataIndex="aaa" edited="false" align="center" renderer="changeToUrl"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003"  width="50" edited="text" edited="false" />
  <odin:gridColumn  header="性别" width="40" dataIndex="aac004"  editor="text"   edited="false" />
  <odin:gridColumn  header="证件类型"  width="80" dataIndex="aaa029" editor="text"  edited="false" />
  <odin:gridColumn  header="证件号码" width="120" dataIndex="aae135"  editor="text"   edited="false" />
  <odin:gridColumn  header="结算流水号"  width="80" dataIndex="aaz216" editor="text"  edited="false"  />
  <odin:gridColumn  header="医疗类别"  width="60" dataIndex="aka130" editor="text"  edited="false"  />
  <odin:gridColumn  header="结算时间"  width="120" dataIndex="akc194" editor="text"  edited="false"  />
  <odin:gridColumn  header="就诊结算日期"  width="80" dataIndex="ake010" editor="text"  edited="false"  />
  <odin:gridColumn  header="费用总额"  width="60" dataIndex="akc264" editor="text"  edited="false"  />
  <odin:gridColumn  header="合计报销金额"  width="80" dataIndex="elc007" editor="text"  edited="false" isLast="true"/>
</odin:gridColumnModel>

<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
 </odin:editgrid>
<script>
	Ext.onReady(function(){
	    query();
	});
</script>
	</odin:form>  
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>


