<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>  
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
 <title>门诊费用审核</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="outpacientVerify.js"></script>
 
<script type="text/javascript" src="queryItemStub.js"></script>
<script type="text/javascript" src="queryFundStub.js"></script>
<script type="text/javascript" src="deductFundSaveStub.js"></script>
<script type="text/javascript" src="changeFundStub.js"></script>


 
<div id="test1">
<table border="0" id="table1" align="center" width="96%"  cellpadding="0" cellspacing="0">
		<tr>
		   <odin:select property="aae044" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo" required="true"
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="24" label="定点机构">		   
  		 	 </odin:select>	
  		 	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
		 
		    <td colspan="2">  
		        <table>
		           <tr>			       
		              <odin:dateEdit property="ake010bg" onkeydown="doTab(this)" onblur="doTime(this)" label="结算日期" required="true" size="10"  />
		              <td nowrap>—</td>
		              <odin:dateEdit property="ake010ed" onkeydown="doTab(this)" onblur="doAae031(this)" required="true" size="10"/>
		           </tr>			
		        </table>		        
		     </td> 
		     <tags:BasicPeopleInfoSimple inputWidth="160"/>
		</tr>
		<tr>     
		     <odin:select property="aka130" label="业务类型"  codeType="aka078" filter=" aaa102 in(1,3) " size="20" />       
		         <odin:select property="eae0201" label="&nbsp;&nbsp;&nbsp;&nbsp;险种类型"     data="['20', '统帐二'],['24', '统帐一'],['27', '老办法'],['29', '单统'],['31', '离休'],['22', '统账'],['33', '统账（离休）']    "   size="10"/>
		  
		 	 <td colspan="2"></td>
             <td colspan="3" align="right"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td> 
        </tr>	
        <odin:hidden property="aaz107"/>
  		<odin:hidden property="akb020"/> 
  		<odin:hidden property="eae020"/> 
  		<odin:hidden property="aac003" />
        <odin:hidden property="aae135" />
		<odin:hidden property="aaz216" />
	    <odin:hidden property="aae283" />
		<odin:hidden property="rownum" />
		<odin:hidden property="eke105" />
		<odin:hidden property="ekz025" />		
		<odin:hidden property="ake010" />
		<odin:hidden property="akc269" />
		
		
		<odin:hidden property="eac001_1" />
		<odin:hidden property="aac003_1" />
		
	</table>
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>
<odin:gridSelectColJs name="ekz025" codeType="ekz025"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akc021" codeType="akc021"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>
<odin:gridWithPagingTool property="gridKc24" autoFill="false" title="门诊就诊信息" pageSize="25" 
      url="/common/pageQueryAction.do?method=query" width="775" height="250" isFirstLoadData="true"   rowDbClick="dorowClick"  >
<odin:gridJsonDataModel id="aaz216" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="aaz216"/>
  <odin:gridDataCol name="aae283"/>
  <odin:gridDataCol name="aaz107"/>
  <odin:gridDataCol name="eae020"/>
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="akc021" />   
  <odin:gridDataCol name="aae044"/>
  <odin:gridDataCol name="aaz217" />
  <odin:gridDataCol name="ake010"/>
  <odin:gridDataCol name="ekc005"/>
  <odin:gridDataCol name="akc264" />
  <odin:gridDataCol name="eke060" type="float"/>
  <odin:gridDataCol name="akc253" type="float"/>
  <odin:gridDataCol name="elc007" type="float"/>
  <odin:gridDataCol name="ekz025" />
  <odin:gridDataCol name="ake029" />
  <odin:gridDataCol name="sbzf" />
  <odin:gridDataCol name="akb067" isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
 <odin:gridRowNumColumn />
  <odin:gridColumn  header="aaz216" dataIndex="aaz216" hidden="true"/>
  <odin:gridColumn  header="aae283" dataIndex="aae283" hidden="true"/>
  <odin:gridColumn  header="aaz107" dataIndex="aaz107" hidden="true"/>

   <odin:gridColumn  header="姓名" dataIndex="aac003" width="70"/>
  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="90"/>
   <odin:gridColumn  header="险种类型" dataIndex="eae020"   codeType="eae020"  editor="select" width="70"/>
  <odin:gridColumn  header="待遇类别" codeType="akc021" hidden="true"  editor="select" edited="false" dataIndex="akc021" width="80"/>
  <odin:gridColumn  header="就诊医院  "  dataIndex="aae044" width="130"/> 
  <odin:gridColumn  header="结算时间"  dataIndex="ake010" width="80"/>
  <odin:gridColumn  header="临床诊断" dataIndex="ekc005" width="80"/>
  <odin:gridColumn  header="就诊号" dataIndex="aaz217" width="80"/>
 
  <odin:gridColumn  header="乙类自负"  dataIndex="eke060" width="80"/>
  <odin:gridColumn  header="自费费用" dataIndex="akc253" width="80"/>
   <odin:gridColumn  header="总费用"  dataIndex="akc264" width="80"/>
   <odin:gridColumn  header="社保支付"  dataIndex="sbzf" width="80"/>
   <odin:gridColumn  header="补充支付"  dataIndex="ake029" width="80"/>
  <odin:gridColumn  header="实际报销费用"  dataIndex="elc007" hidden="true" width="80"/>

  <odin:gridColumn  header="现金支付"   dataIndex="akb067"  width="80"  />
    <odin:gridColumn  header="月结算状态"   dataIndex="ekz025" codeType="ekz025"   editor="select"   width="80"  />
   <odin:gridColumn  header="详细" width="100" dataIndex="aaz216"   renderer="opsenToDetail"  width="80" isLast="true"/>
  
</odin:gridColumnModel>
<odin:gridJsonData>
        {'totalCount':0,
	 		'data':[]
			    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>
 <odin:form action="/com/insigma/siis/local/module/medicalmgmt/outpacientverify/SaveAction.do?method=save" method="post">
	<odin:gridSelectColJs name="akc269" codeType="akc269"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eka014" codeType="eka014"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eke105" codeType="eke105"></odin:gridSelectColJs>
	<odin:editgrid autoFill="false" property="grid2" width="780" height="200" title="基金扣款明細"  afteredit="savefund" collapsible="false" isFirstLoadData="false">
		<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
	     <odin:gridDataCol name="eac001" />
         <odin:gridDataCol name="aac003" />
		<odin:gridDataCol name="akb020" />
		<odin:gridDataCol name="aaz308" />
		<odin:gridDataCol name="aaz107" />
		<odin:gridDataCol name="aaz217" />
		<odin:gridDataCol name="aaz216" />
		<odin:gridDataCol name="aae283" />
		<odin:gridDataCol name="ake010" />
		<odin:gridDataCol name="eae020" />
		<odin:gridDataCol name="akb020" />		
			
			<odin:gridDataCol name="aaz215" />
			<odin:gridDataCol name="eka014" />
				<odin:gridDataCol name="eke105" />
			<odin:gridDataCol name="aae019" />
			<odin:gridDataCol name="akc265" />
			<odin:gridDataCol name="akc269" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			 <odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
             <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="90"/>
			<odin:gridColumn  header=" " dataIndex="akb020"  hidden="true"  width="100"/>
			<odin:gridColumn  header="aaz308" dataIndex="aaz308"    hidden="true"    width="100"/>
			<odin:gridColumn  header=" " dataIndex="aaz107"  hidden="true"   width="100"/>
			<odin:gridColumn  header=" " dataIndex="aaz217"  hidden="true"  width="100"/>
			<odin:gridColumn  header=" " dataIndex="aaz216"  hidden="true"  width="100"/>
			<odin:gridColumn  header="结算次序号" dataIndex="aae283"      hidden="true"   width="100"/>
			<odin:gridColumn  header="就诊结算日期" dataIndex="ake010"     hidden="true"   width="100"/>
			<odin:gridColumn  header="医保小险种类型" dataIndex="eae020"   hidden="true"   width="100"/>
			
			<odin:gridColumn  header="序号" dataIndex="aaz215"  hidden="true"   width="100"/>
		    <odin:gridColumn  header="基金类别" dataIndex="eka014"  edited="false" codeType="eka014" onSelect="doselect" editor="select" width="100"/>
			 <odin:gridColumn  header="目录分类" dataIndex="eke105"  edited="false" codeType="eke105" onSelect="doselect1" editor="select" width="100"/>
			
			<odin:gridColumn  header="金额" dataIndex="aae019"   width="100"/>
			<odin:gridEditColumn  header="扣除金额" dataIndex="akc265"  editor="number"   edited="true"  width="100"/>
			<odin:gridEditColumn header="扣除原因" dataIndex="akc269"   editor="select"  codeType="akc269"  onSelect="doselect" edited="true"  width="100" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
     </odin:gridJsonData>
	</odin:editgrid>


	</odin:form>
	<script>
Ext.onReady(function(){	
		var date=SysParam.sysdate;
		 document.all.ake010ed.value=date.format('Y-m-d');
		 date.setDate(date.getDate()-10);
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		 
		 document.all.ake010bg.value=date.getFullYear()+"-"+mm+"-"+dd;	
		 
	 
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

