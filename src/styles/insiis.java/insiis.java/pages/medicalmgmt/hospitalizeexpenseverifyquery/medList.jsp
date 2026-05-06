<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<html>
<head>
<%
	request.getContextPath();
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>费用明细</title>
<odin:head/>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="medList.js"></script>

<odin:hidden property="flag1"/>
<odin:hidden property="akc269"/>
<odin:hidden property="ekz025"/>
<odin:hidden property="flag"/>
<odin:hidden property="rownum"/>
</head>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
 

 <br>
  <div id="test1">
<table border="0" id="table1" align="center" width="98%"  cellpadding="0" cellspacing="0">
	<odin:textEdit property="ake001" label="中心目录编码" size="15"  />
	<odin:textEdit property="ake002" label="中心目录名称" size="15"  />
	<odin:textEdit property="ake005" label="医院目录编码" size="15" colspan="2" />
	<odin:textEdit property="ake006" label="医院目录名称" size="24" colspan="2" />
	<tr>
		<td colspan="5" > 
		<table>
		<tr>			       
			<odin:dateEdit property="ake007bg" onkeydown="doTab(this)" onblur="doTime(this)" label="&nbsp;&nbsp;&nbsp;费用发生日期"   size="10"  />
		    <td nowrap>—</td>
		    <odin:dateEdit property="ake007ed" onkeydown="doTab(this)" onblur="doAae031(this)"   size="10"/>
		    <TD>   </TD>
		    <odin:select property="fymxpx" label="排序类型" codeType="FYMXPX" colspan="1"   size="10" />
		</tr>		           			
		</table>		        
    	</td> 
 		<td><odin:button text="查询(<U>Q</U>)" handler ="query" /> 
	</tr>
</table>
</div>    
<odin:tab id="tab" width="98%" height="555" tabchange="beforeTabChange">
	<odin:tabModel>
		<odin:tabItem title="药品费用明细" id="tab1"></odin:tabItem>
		<odin:tabItem title="诊疗费用明细" id="tab2" isLast="true"></odin:tabItem>
	</odin:tabModel>
	
	<odin:tabCont itemIndex="tab1" className="tab1">
		<table>
			<tr>
				<odin:hidden property="aaz217"  /> 
				<odin:hidden property="aaz216"  />
				<odin:hidden property="aae283"  />
				<odin:hidden property="aka063"  />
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
	 <odin:toolBar property="floatToolBar" applyTo="tab" >
	<odin:fill/>
	<odin:buttonForToolBar  text="数据导出"  handler="expPersonInfo"isLast="true"  />
	</odin:toolBar>
</odin:tab>

<odin:gridSelectColJs name="aka063" codeType="AKA063"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eke062" codeType="EKE062"></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid2" autoFill="false"  pageSize="500" rowDbClick="rowDB" applyTo="gridDiv_grid2" forceNoScroll="false" 
	applyTo="gridDiv_grid1" url="/common/pageQueryAction.do?method=query" width="983" height="500" isFirstLoadData="true" >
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
		  <odin:gridDataCol name="aka065s" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="aka063" />
		  <odin:gridDataCol name="ake002" />
		  <odin:gridDataCol name="ake005" />
		  <odin:gridDataCol name="gam001" />
		  <odin:gridDataCol name="ake006" />     
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="eke056" />
		  <odin:gridDataCol name="eke093" />
		  <odin:gridDataCol name="ake003" />
		  <odin:gridDataCol name="aka043" />
		  <odin:gridDataCol name="aka061" />
		  <odin:gridDataCol name="aka074" />
		  <odin:gridDataCol name="aka041" />
		  <odin:gridDataCol name="eke001" />
		  <odin:gridDataCol name="ake0061" />    
		  <odin:gridDataCol name="aka070" />
		  <odin:gridDataCol name="aka0741" />
		  <odin:gridDataCol name="eke0011" />
		  <odin:gridDataCol name="eke062" />
		  <odin:gridDataCol name="aka068" type="float" />
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="zlbl"  />
		  <odin:gridDataCol name="zlje" type="float" />
		  <odin:gridDataCol name="zfbl"  />
		  <odin:gridDataCol name="zfje" type="float" />
		  <odin:gridDataCol name="kbje" type="float" />
	      <odin:gridDataCol name="ake007" />
	      <odin:gridDataCol name="akc269" />
	      <odin:gridDataCol name="eke112" />
	      <odin:gridDataCol name="aae036" />
    	  <odin:gridDataCol name="eke047" />
          <odin:gridDataCol name="eke004" />
   		  <odin:gridDataCol name="bzl" />
   		  <odin:gridDataCol name="aka070b" />
      	  <odin:gridDataCol name="aae013" />
		  <odin:gridDataCol name="aka075"  isLast="true" /> 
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
		  <odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true"/>
		  <odin:gridColumn  header="收费类别"  dataIndex="aka063"  codeType="aka063" editor="select"  width="60"/>
		  <odin:gridColumn  header="社保目录类别" dataIndex="ake003" hidden="true"/>
		  <odin:gridColumn  header="自负分类" dataIndex="aka065s" width="80"/>
		  <odin:gridColumn  header="中心编码" dataIndex="ake001" width="115"/>
		  <odin:gridColumn  header="中心名称" dataIndex="ake002"  width="160"/>
	      <odin:gridColumn  header="中心剂型" dataIndex="aka070b" width="60"/>
	      <odin:gridColumn  header="限制标记" dataIndex="eke047" width="60"/>
	      <odin:gridColumn  header="批次" dataIndex="eke004" width="60"/>
		  <odin:gridColumn  header="医院编码" dataIndex="ake005" width="80"/>
		  <odin:gridColumn  header="目录国家编码" dataIndex="gam001" width="100"/>
		  <odin:gridColumn  header="医院名称" dataIndex="ake006" width="200"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="60"/>
		  <odin:gridColumn  header="费用发生时间" dataIndex="eke112" width="125"/>
		  <odin:gridColumn  header="费用上传时间" dataIndex="aae036" width="125"/>
		  <odin:gridColumn  header="贴数" dataIndex="eke056" width="40"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="60"/>
		  <odin:gridColumn  header="数量" dataIndex="akc226" width="60"/>
		  <odin:gridColumn  header="金额" dataIndex="aae019" width="60"/>
		  <odin:gridColumn  header="超限自费" dataIndex="eke062" codeType="EKE062" editor="select" width="60"/>
		  <odin:gridColumn  header="自负比例" dataIndex="zlbl" width="60"/>
		  <odin:gridColumn  header="自负金额" dataIndex="zlje" width="60"/>
		  <odin:gridColumn  header="自费比例" dataIndex="zfbl" width="60"/>
		  <odin:gridColumn  header="自费金额" dataIndex="zfje" width="60"/>
		  <odin:gridColumn  header="可报金额" dataIndex="kbje" width="60"/>
		  <odin:gridColumn  header="扣除原因" hidden="true" dataIndex="akc269" width="80" />
	   	  <odin:gridColumn  header="费用发生日期" hidden="true" dataIndex="ake007" width="72"/>
          <odin:gridColumn  header="招标通用名" dataIndex="aka043" width="70"/>
          <odin:gridColumn  header="招标商品名" dataIndex="aka061" width="70"/>
          <odin:gridColumn  header="规格" dataIndex="aka074"  width="70"/>
          <odin:gridColumn  header="转换比" dataIndex="aka041" width="70"/>
          <odin:gridColumn  header="生产产家" dataIndex="eke001" width="70"/>
		  <odin:gridColumn  header="医院名称" dataIndex="ake0061" width="200"/>
          <odin:gridColumn  header="商品名" dataIndex="aka0611" width="70"/>
		  <odin:gridColumn  header="医院剂型" dataIndex="aka070" width="70"/>
          <odin:gridColumn  header="医院规格" dataIndex="aka0741"  width="70"/>
          <odin:gridColumn  header="医院包装量" dataIndex="bzl"  width="70"/>
          <odin:gridColumn  header="医院生产产家" dataIndex="eke0011" width="70"/>
	      <odin:gridColumn  header="处方号" dataIndex="eke093" width="60"/>
	      <odin:gridColumn  header="医嘱序号" dataIndex="eke057"   width="60"/>
	      <odin:gridColumn  header="限制内容" dataIndex="aae013"   width="980"/>
		  <odin:gridColumn  header="扣除类别" dataIndex="aka075" hidden="true"     isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{
	        data:[]
	    }
	    </odin:gridJsonData>
</odin:gridWithPagingTool>
		  
<odin:gridWithPagingTool property="grid3" autoFill="false" pageSize="500" rowDbClick="rowDB"   applyTo="gridDiv_grid2" forceNoScroll="false" 
      url="/common/pageQueryAction.do?method=query" width="983" height="480" isFirstLoadData="true" >
		<odin:gridJsonDataModel >
		  <odin:gridDataCol name="ake010" />
		  <odin:gridDataCol name="aaz212" />
		  <odin:gridDataCol name="aac001" />
		  <odin:gridDataCol name="ake003" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="aae283" />
		  <odin:gridDataCol name="aka065s" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="aka063" />
		  <odin:gridDataCol name="ake002" />
		  <odin:gridDataCol name="ake005" />
		  <odin:gridDataCol name="gam001" />
		  <odin:gridDataCol name="ake006" />
		  <odin:gridDataCol name="eke062" />
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float" />
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="zlbl"  />
		  <odin:gridDataCol name="zlje" type="float" />
		  <odin:gridDataCol name="zfbl"  />
		  <odin:gridDataCol name="zfje" type="float" />
		  <odin:gridDataCol name="kbje" type="float" />
          <odin:gridDataCol name="ake007"  />
          <odin:gridDataCol name="eke112"  />
          <odin:gridDataCol name="aae036"  />
		  <odin:gridDataCol name="akc265" type="float" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn  header="ake010" dataIndex="ake010" hidden="true"/>
		  <odin:gridColumn  header="aaz212" dataIndex="aaz212" hidden="true"/>
		  <odin:gridColumn  header="aac001" dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="aaz107" dataIndex="aaz107" hidden="true"/>
		  <odin:gridColumn  header="aaz217" dataIndex="aaz217" hidden="true"/>
		  <odin:gridColumn  header="ake003" dataIndex="ake003" hidden="true"/>
		  <odin:gridColumn  header="aaz216" dataIndex="aaz216" hidden="true"/>
		  <odin:gridColumn  header="aaz213" dataIndex="aaz213" hidden="true"/>
		  <odin:gridColumn  header="aaz210" dataIndex="aaz210" hidden="true"/>
		  <odin:gridColumn  header="收费类别"  dataIndex="aka063"  codeType="aka063" editor="select"  width="60"/>
		  <odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true"/>
		  <odin:gridColumn  header="自负分类" dataIndex="aka065s" width="80"/>
		  <odin:gridColumn  header="中心编码" dataIndex="ake001" width="115"/>
		  <odin:gridColumn  header="中心名称" dataIndex="ake002"   width="160"/>
		  <odin:gridColumn  header="医院编码" dataIndex="ake005" width="80"/>
		  <odin:gridColumn  header="目录国家编码" dataIndex="gam001" width="100"/>
		  <odin:gridColumn  header="医院名称" dataIndex="ake006" width="200"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="60"/>
		  <odin:gridColumn  header="费用发生时间" dataIndex="eke112" width="125"/>
		  <odin:gridColumn  header="费用上传时间" dataIndex="aae036" width="125"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="60"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="60"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="60"/>
		  <odin:gridColumn  header="自费比例"  dataIndex="zfbl" hidden="true" width="60"/>
		  <odin:gridColumn  header="超限自费"  dataIndex="eke062"  codeType="EKE062" editor="select"  width="60"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="zlbl" width="60"/>
		  <odin:gridColumn  header="自负金额"  dataIndex="zlje" width="60"/>
		  <odin:gridColumn  header="自费比例"  dataIndex="zfbl" width="60"/>
		  <odin:gridColumn  header="自费金额"  dataIndex="zfje" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="kbje" width="60"/>
		  <odin:gridColumn  header="扣除金额"  dataIndex="akc265" editor="number" hidden="true" edited="true"  width="60" />
		  <odin:gridColumn  header="费用发生日期" hidden="true"  dataIndex="ake007" width="80"/>
	      <odin:gridColumn  header="医嘱序号"  dataIndex="eke057" width="60" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
	    </odin:gridJsonData>
</odin:gridWithPagingTool>
<script>
Ext.onReady(function(){
	var param={}
		param.aaz216='<%=request.getParameter("aaz216")%>';
	document.all.aaz216.value=param.aaz216;
		param.aae283='<%=request.getParameter("aae283")%>';
	document.all.aae283.value=param.aae283;
		param.aka063='<%=request.getParameter("aka063")%>'.replace(/(^\s*)|(\s*$)/g, "");
	document.all.aka063.value=param.aka063;
	if('<%=request.getParameter("biaoji")%>'=='-1'){
		mingxibiao=" Kci4 ";
		tablekc25=" Kci5 ";
		tablekc29=" Kci2 ";
	}
	if(query.aaz216!=""&&query.aae283!=""){
		//medListquery(query);
		query();
	}
});
</script> 
</odin:base>
</body>
</html>

