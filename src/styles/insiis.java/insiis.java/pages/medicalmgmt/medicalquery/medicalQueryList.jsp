<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>费用明细</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="medicalQueryList.js"></script>
<script type="text/javascript" src="queryItemStub.js"></script>
<script type="text/javascript" src="deductSaveStub.js"></script>

<odin:hidden property="flag1"/>
<odin:hidden property="akc269"/>
<odin:hidden property="ekz025"/>
<odin:hidden property="flag"/>
<odin:hidden property="rownum"/>
</head>
<body>
<odin:base>
<br>
<div id="test1">
<table border="0" id="table1" align="center" width="96%"  cellpadding="0" cellspacing="0">
	<odin:textEdit property="ake001" label="中心目录编码" size="15"  />
	<odin:textEdit property="ake002" label="中心目录名称" size="15"  />
	<odin:textEdit property="ake005" label="医院目录编码" size="15" colspan="2" />
	<td></td>
	<odin:textEdit property="ake006" label="医院目录名称" size="24" colspan="2" />
	<tr>
		<td colspan="5" > 
			<table>
			<tr>			       
		    	<odin:dateEdit property="ake007bg" onkeydown="doTab(this)" onblur="doTime(this)" label="&nbsp;&nbsp;&nbsp;费用发生日期"   size="10"  />
		    	<td nowrap>—</td>
		        <odin:dateEdit property="ake007ed" onkeydown="doTab(this)" onblur="doAae031(this)"   size="10"/>
		        <TD></TD>
		        <odin:select property="fymxpx" label="排序类型" codeType="FYMXPX" colspan="1"   size="10" />
		    </tr>		           			
		    </table>		        
    	</td> 
 		<td><odin:button text="查询(<U>Q</U>)" handler ="query" /> 
	</tr>
</table>
</div> 
<odin:tab id="tab" width="98%" height="450" tabchange="beforeTabChange">
	<odin:tabModel>
		<odin:tabItem title="药品费用明细" id="tab1"></odin:tabItem>
		<odin:tabItem title="诊疗费用明细" id="tab2" isLast="true"></odin:tabItem>
	</odin:tabModel>
	<odin:tabCont itemIndex="tab1" className="tab1">
		<table>
			<tr>
				<odin:hidden property="eae020" value='<%=request.getParameter("eae020")%>'/>
				<odin:hidden property="aaz216" value='<%=request.getParameter("aaz216")%>'/>
				<odin:hidden property="aae283" value='<%=request.getParameter("aae283")%>'/>
				<td width="770" height="111"   >
				<div id="gridDiv_grid1"></div>
				</td>
			</tr>
		</table>
	</odin:tabCont>
	<odin:tabCont itemIndex="tab2" className="">
		<table>
			<tr>
				<td width="800" height="100"  >
				<div id="gridDiv_grid2"></div>
				</td>
			</tr>
		</table>
	</odin:tabCont>
</odin:tab>



<odin:gridSelectColJs name="eke062" codeType="EKE062"></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid2" autoFill="false"  pageSize="500"  applyTo="gridDiv_grid2" forceNoScroll="false" applyTo="gridDiv_grid1"
      url="/common/pageQueryAction.do?method=query" rowDbClick="rowDB" width="995" height="420" isFirstLoadData="true" >
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		  <odin:gridDataCol name="ake010" />
		  <odin:gridDataCol name="aaz212" />
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="aae283" />
		  <odin:gridDataCol name="ake001" />
		 <odin:gridDataCol name="ake003" />
		  <odin:gridDataCol name="eke093" />
		  <odin:gridDataCol name="ake002" />
		  <odin:gridDataCol name="ake005" />
		  <odin:gridDataCol name="ake006" />     
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="eke056" />
		  <odin:gridDataCol name="aka043" />
		  <odin:gridDataCol name="aka061" />
		  <odin:gridDataCol name="aka074" />
		  <odin:gridDataCol name="aka041" />
		  <odin:gridDataCol name="eke001" />
		  <odin:gridDataCol name="aka070" />
		   <odin:gridDataCol name="eke062" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="zfbl"  />
		  <odin:gridDataCol name="zlbl"  />
		  <odin:gridDataCol name="zfje" type="float" />
		  <odin:gridDataCol name="zlje" type="float" />
		  <odin:gridDataCol name="kbje" type="float" />
	      <odin:gridDataCol name="ake007" />
	      <odin:gridDataCol name="akc269" />
		  <odin:gridDataCol name="ekz025" />
		   <odin:gridDataCol name="eke112" />
		  <odin:gridDataCol name="aka075"  isLast="true"/> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn  header="ake010" dataIndex="ake010" hidden="true"/>
		  <odin:gridColumn  header="aaz212" dataIndex="aaz212" hidden="true"  />
		  <odin:gridColumn  header="aac001" dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="aaz107" dataIndex="aaz107" hidden="true"/>
		  <odin:gridColumn  header="aaz217" dataIndex="aaz217" hidden="true"/>
		  <odin:gridColumn  header="aaz216" dataIndex="aaz216" hidden="true"/>
		  <odin:gridColumn  header="aaz213" dataIndex="aaz213" hidden="true"/>
		  <odin:gridColumn  header="aaz210" dataIndex="aaz210" hidden="true"/>
		  <odin:gridColumn  header="ake003" dataIndex="ake003" hidden="true"/>
		  <odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true"/>
		  <odin:gridColumn  header="医嘱序号" dataIndex="eke057"  hidden="true" width="60"/>
		  <odin:gridColumn  header="处方号" dataIndex="eke093"   width="60"/>
		  <odin:gridColumn  header="中心编码" dataIndex="ake001" width="115"/>
		  <odin:gridColumn  header="医院编码" dataIndex="ake005" width="115"/>
		  <odin:gridColumn  header="中心名称" dataIndex="ake002"  width="160"/>
		  <odin:gridColumn  header="医院名称" dataIndex="ake006" width="160"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="60"/>
		  <odin:gridColumn  header="贴数" dataIndex="eke056" width="60"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="60"/>
		  <odin:gridColumn  header="数量" dataIndex="akc226" width="60"/>
		  <odin:gridColumn  header="金额" dataIndex="aae019" width="60"/>
		  <odin:gridColumn  header="自负比例" dataIndex="zlbl" width="60"/>
		  <odin:gridColumn  header="自负金额" dataIndex="zlje" width="60"/>
		  <odin:gridColumn  header="自费比例" dataIndex="zfbl" width="60"/>
		  <odin:gridColumn  header="自费金额" dataIndex="zfje" width="60"/>
   	      <odin:gridColumn  header="超限自费" dataIndex="eke062"  codeType="EKE062" editor="select"  width="60"/>
		  <odin:gridColumn  header="可报金额" dataIndex="kbje" width="60"/>
          <odin:gridColumn  header="招标通用名" dataIndex="aka043"  width="70"/>
          <odin:gridColumn  header="招标商品名" dataIndex="aka061"  width="70"/>
          <odin:gridColumn  header="规格" dataIndex="aka074"  width="70"/>
          <odin:gridColumn  header="转换比" dataIndex="aka041"  width="70"/>
          <odin:gridColumn  header="生产产家" dataIndex="eke001"  width="70"/>
		  <odin:gridColumn  header="剂型" dataIndex="aka070" width="70"/>
		  <odin:gridColumn  header="扣除原因" dataIndex="akc269" hidden="true" width="80" />
	      <odin:gridColumn  header="费用发生日期" hidden="true"  dataIndex="ake007" width="80"/>
	      <odin:gridColumn  header="费用发生时间" dataIndex="eke112" width="150"/>
          <odin:gridColumn  header="月结算状态" dataIndex="ekz025"  hidden="true" width="80" />
		  <odin:gridColumn  header="扣除类别" dataIndex="aka075" hidden="true" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{
	        data:[]
	    }
	    </odin:gridJsonData>
</odin:gridWithPagingTool>
		  
<odin:gridWithPagingTool property="grid3" autoFill="false" pageSize="500"  applyTo="gridDiv_grid2" forceNoScroll="false" 
      url="/common/pageQueryAction.do?method=query"  rowDbClick="rowDB" width="995" height="400" isFirstLoadData="true" >
		<odin:gridJsonDataModel >
		  <odin:gridDataCol name="ake010" />
		  <odin:gridDataCol name="aaz212" />
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="aae283" />
		  <odin:gridDataCol name="ake003" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />
		  <odin:gridDataCol name="ake005" />
		  <odin:gridDataCol name="ake006" />   
		  <odin:gridDataCol name="eke062" />     
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="zfbl"  />
		  <odin:gridDataCol name="zfje" type="float" />
		  <odin:gridDataCol name="kbje" type="float" />
          <odin:gridDataCol name="ake007"  />
		  <odin:gridDataCol name="akc265" type="float" />
		  <odin:gridDataCol name="eke112" type="float" />
		  <odin:gridDataCol name="ekz025" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn  header="ake010" dataIndex="ake010" hidden="true"/>
		  <odin:gridColumn  header="aaz212" dataIndex="aaz212" hidden="true"/>
		  <odin:gridColumn  header="aac001" dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="aaz107" dataIndex="aaz107" hidden="true"/>
		  <odin:gridColumn  header="aaz217" dataIndex="aaz217" hidden="true"/>
		  <odin:gridColumn  header="aaz216" dataIndex="aaz216" hidden="true"/>
		  <odin:gridColumn  header="aaz213" dataIndex="aaz213" hidden="true"/>
		  <odin:gridColumn  header="aaz210" dataIndex="aaz210" hidden="true"/>
		  <odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true"/>
		  <odin:gridColumn  header="ake003" dataIndex="ake003" hidden="true"/>
		  <odin:gridColumn  header="医嘱序号"  dataIndex="eke057"  hidden="true" width="60"/>
		  <odin:gridColumn  header="中心编码" dataIndex="ake001" width="115"/>
		  <odin:gridColumn  header="医院编码" dataIndex="ake005" width="115"/>
		  <odin:gridColumn  header="中心名称" dataIndex="ake002"   width="160"/>
		  <odin:gridColumn  header="医院名称" dataIndex="ake006" width="160"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="60"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="60"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="60"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="60"/>
		  <odin:gridColumn  header="自费比例"  dataIndex="zfbl" width="60"/>
		  <odin:gridColumn  header="自费金额"  dataIndex="zfje" width="60"/>   
		  <odin:gridColumn  header="可报金额"  dataIndex="kbje" width="60"/>
	      <odin:gridColumn  header="超限自费"  dataIndex="eke062"  codeType="EKE062" editor="select"  width="60"/>
		  <odin:gridEditColumn  header="扣除金额"  dataIndex="akc265" editor="number" hidden="true" edited="true"  width="60" />
	      <odin:gridColumn  header="费用发生日期" hidden="true"  dataIndex="ake007" width="80"/>
	      <odin:gridColumn  header="费用发生时间"   dataIndex="eke112" width="150"/>
	      <odin:gridColumn  header="月结算状态"  dataIndex="ekz025"  hidden="true"  width="80"  isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
	    </odin:gridJsonData>
</odin:gridWithPagingTool>
<script>
	Ext.onReady(function(){	
		var query={}
			query.aaz216=document.all.aaz216.value;
			query.aae283=document.all.aae283.value;
		if(query.aae283!=null){
		     medListquery(query);
		}
	});
	    
	
</script> 
</odin:base>
</body>
</html>

