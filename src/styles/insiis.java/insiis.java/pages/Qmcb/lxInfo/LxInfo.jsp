<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%	
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
	response.setCharacterEncoding("GBK");
%>
       
<odin:head/>
<odin:MDParam></odin:MDParam> 
<script type="text/javascript" src="hsjoStub.js"></script>
<script type="text/javascript" src="LxInfo.js"></script>
<script type="text/javascript" src="selectAllStub.js"></script>
<script type="text/javascript" src="infoBC21aStub.js"></script>
<script type="text/javascript" src="infoBC22aStub.js"></script>
<script type="text/javascript" src="infoAB11Stub.js"></script>
<script type="text/javascript" src="infoBB01Stub.js"></script>
<script type="text/javascript" Src="infoBB02Stub.js"></script>
</head>  
<body>    
<odin:base>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<form name="clearForm">
<odin:tab id="tab" width="100%" height="750" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="人员基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="人员参保信息" id="tab2"></odin:tabItem>
       <odin:tabItem title="人员待遇信息" id="tab3"></odin:tabItem>
       <odin:tabItem title="单位工商登记注册信息" id="tab4"></odin:tabItem>
       <odin:tabItem title="单位参保信息列表" id="tab5"></odin:tabItem>
       <odin:tabItem title="单位列表" id="tab6" isLast="true"></odin:tabItem>     
   </odin:tabModel>
   <odin:tabCont itemIndex="tab1" className="tab1">		
   <odin:groupBox title="查询数据">
   <table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
		<tr>
			<odin:textEdit property="aac147" label="身份证号码"></odin:textEdit>
			<odin:textEdit property="aac003" label="姓名"></odin:textEdit>
			<odin:select property="hskw" label="会商勘误" codeType="HSKW"></odin:select>
		</tr>
		<tr>
			<odin:select property="lxlx" label="轮询类型" filter="aaa102 in('1000','2000','2001','3000','4000','4001')" codeType="LXLX"></odin:select>
			<odin:dateEdit property="tradedate" label="交易日期"></odin:dateEdit>
			<td><odin:button handler="sl" text="查询"></odin:button> </td>
		</tr>
	</table> 
	</odin:groupBox>
	<odin:gridSelectColJs name="aab301" codeType="AAA027_1" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="bab004" codeType="AAA027_1" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac009" codeType="AAC009" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac058" codeType="AAA029" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="list1" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="750" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query" rowDbClick="showwin">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aac001"/> 
	  			<odin:gridDataCol name="aab301"/> 
	 			 <odin:gridDataCol name="aac058"/>
	  			<odin:gridDataCol name="aac147"/>  
				<odin:gridDataCol name="aac003"/> 
	  			<odin:gridDataCol name="aac004"/>
				<odin:gridDataCol name="aac006"/>
	  			<odin:gridDataCol name="aac005"/>
	  			<odin:gridDataCol name="bab004"/> 
	  			<odin:gridDataCol name="aac009"/>
	  			<odin:gridDataCol name="aae006"/> 
	  			<odin:gridDataCol name="aav060"/>   
  				<odin:gridDataCol name="xxzy"/>
  				<odin:gridDataCol name="aac001jzbu"/>
  				<odin:gridDataCol name="aac001jz"/>
  				<odin:gridDataCol name="hskwlsh"/>
  				<odin:gridDataCol name="tradedate1"/>
			  	 <odin:gridDataCol name="lxpch" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="人员编号" width="100" edited="false" dataIndex="aac001" />
	  			<odin:gridColumn  header="行政区划代码" width="100"  dataIndex="aab301" editor="select" codeType="AAA027_1" edited="false"/>
	  			<odin:gridColumn  header="证件类型" width="100" dataIndex="aac058" editor="select" codeType="AAA029" edited="false"/>
	  			<odin:gridColumn  header="身份证号码" width="150" dataIndex="aac147"  edited="false"/>
				<odin:gridColumn  header="姓名" width="60" dataIndex="aac003"  edited="false"/>
	  			<odin:gridColumn  header="性别" width="30" dataIndex="aac004" editor="select" codeType="AAC004" />
				<odin:gridColumn  header="出生日期" width="100" dataIndex="aac006" />
	 			<odin:gridColumn  header="联系电话" width="100" dataIndex="aac005" />
	  			<odin:gridColumn  header="户籍地区"  width="100" dataIndex="bab004" editor="select" codeType="AAA027_1"/>
	  			<odin:gridColumn  header="户口性质" width="100" dataIndex="aac009" editor="select" codeType="AAC009" edited="false"/>
	  			<odin:gridColumn  header="地址" width="100" dataIndex="aae006" edited="false"/>
	  			<odin:gridColumn  header="生存状态" width="100"  dataIndex="aav060"  edited="false"/>
	  			<odin:gridColumn  header="备注"  width="350"  dataIndex="xxzy"  edited="false"/>
	  			<odin:gridColumn  header="部级人员id" width="100" hidden="true" dataIndex="aac001jzbu"  edited="false" />
	  			<odin:gridColumn  header="部级人员id" width="100" hidden="true" dataIndex="aac001jz"  edited="false" />
				<odin:gridColumn  header="会商" width="100" hidden="true" dataIndex="hskwlsh"  edited="false" />
				<odin:gridColumn  header="交易日期" width="120" dataIndex="tradedate1"  edited="false" />
				<odin:gridColumn  header="轮询批次号" width="100" hidden="true" dataIndex="lxpch"  edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</odin:tabCont>
	
   <odin:tabCont itemIndex="tab2" className="">		
   		<odin:groupBox title="查询数据">
   <table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut />
		<tr>
			<odin:textEdit property="aac002a" label="社会保障号"></odin:textEdit>
			<odin:textEdit property="aac003a" label="姓名"></odin:textEdit>
			<odin:select property="hskwa" label="会商勘误" codeType="HSKW"></odin:select>
		</tr>
		<tr>
		<odin:dateEdit property="tradedatea" label="交易日期"></odin:dateEdit>
			<odin:select property="lxlxa" filter="aaa102 in('2002','4000')" label="轮询类型" codeType="LXLX"></odin:select>
			<td><odin:button handler="sll" text="查询"></odin:button> </td>
		</tr>
	</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aab301a" codeType="AAA027_1" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae140a" codeType="AAE140" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac008a" codeType="AAC008" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac031a" codeType="AAC031" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="list2" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="750" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query" rowDbClick="showwin2">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aac002a"/> 
	  			<odin:gridDataCol name="aab301a"/> 
				<odin:gridDataCol name="aac003a"/>
	  			<odin:gridDataCol name="aab004a"/>
	  			<odin:gridDataCol name="baz023a"/> 
	  			<odin:gridDataCol name="aae140a"/>
	  			<odin:gridDataCol name="aac008a"/> 
	  			<odin:gridDataCol name="aac031a"/>   
  				<odin:gridDataCol name="baz159a"/>
  				<odin:gridDataCol name="xxzya"/>
  				<odin:gridDataCol name="aac001jzbua"/>
  				<odin:gridDataCol name="aac001jza"/>
  				<odin:gridDataCol name="hskwlsha"/>
  				<odin:gridDataCol name="tradedate2"/>
			  	 <odin:gridDataCol name="lxpcha" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="社会保障号" width="120" edited="false" dataIndex="aac002a" />
	  			<odin:gridColumn  header="行政区划代码" width="100"  dataIndex="aab301a" editor="select" codeType="AAA027_1" edited="false"/>
				<odin:gridColumn  header="姓名" width="60" dataIndex="aac003a"  edited="false"/>
				<odin:gridColumn  header="单位" width="100" dataIndex="aab004a" />
	 			<odin:gridColumn  header="参保情况" width="100" dataIndex="baz023a" />
	  			<odin:gridColumn  header="险种类型"  width="100" dataIndex="aae140a" editor="select" codeType="AAA140" />
	  			<odin:gridColumn  header="参保状态" width="100" dataIndex="aac008a" editor="select" codeType="AAC008" edited="false"/>
	  			<odin:gridColumn  header="缴费状态" width="100" dataIndex="aac031a"  editor="select" codeType="AAC031" edited="false"/>
	  			<odin:gridColumn  header="备注"  width="350"  dataIndex="xxzya"  edited="false"/>
	  			<odin:gridColumn  header="部级人员id" width="100" hidden="true" dataIndex="aac001jzbua"  edited="false" />
				<odin:gridColumn  header="部级人员id" width="100" hidden="true" dataIndex="aac001jza"  edited="false" />
				<odin:gridColumn  header="会商" width="100" hidden="true" dataIndex="hskwlsh"  edited="false" />
				<odin:gridColumn  header="交易日期" width="120" dataIndex="tradedate2"  edited="false" />
				<odin:gridColumn  header="轮询批次号" width="100" hidden="true" dataIndex="lxpcha"  edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</odin:tabCont>
	 
   <odin:tabCont itemIndex="tab3" className="">		
   <odin:groupBox title="查询数据">
   <table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
		<tr>
			<odin:textEdit property="aac002b" label="社会保障号"></odin:textEdit>
			<odin:textEdit property="aac003b" label="姓名"></odin:textEdit>
			<odin:select property="hskwb" label="会商勘误" codeType="HSKW"></odin:select>
		</tr>
		<tr>
		<odin:dateEdit property="tradedateb" label="交易日期"></odin:dateEdit>
			<odin:select property="lxlxb" filter="aaa102 in('2003','3000')" label="轮询类型" codeType="LXLX"></odin:select>
			<td><odin:button handler="slll" text="查询"></odin:button> </td>
		</tr>
	</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aab301b" codeType="AAA027_1" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aic161b" codeType="AIC161" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae116b" codeType="AAE116" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="list3" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="750" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query" rowDbClick="showwin3">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aac002b"/> 
	  			<odin:gridDataCol name="aab301b"/> 
				<odin:gridDataCol name="aac003b"/> 
				<odin:gridDataCol name="aic161b"/>
	  			<odin:gridDataCol name="aic162b"/>
	  			<odin:gridDataCol name="aab004b"/> 
	  			<odin:gridDataCol name="aae140b"/>
	  			<odin:gridDataCol name="aae116b"/> 
	  			<odin:gridDataCol name="eic009b"/>   
  				<odin:gridDataCol name="xxzyb"/>
  				<odin:gridDataCol name="aac001jzbub"/>
  				<odin:gridDataCol name="aac001jzb"/>
  				<odin:gridDataCol name="hskwlshb"/>
  				<odin:gridDataCol name="tradedate3"/>
			  	 <odin:gridDataCol name="lxpchb" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="社会保障号" width="120" edited="false" dataIndex="aac002b" />
	  			<odin:gridColumn  header="行政区划代码" width="100"  dataIndex="aab301b" editor="select" codeType="AAA027_1" edited="false"/>
				<odin:gridColumn  header="姓名" width="60" dataIndex="aac003b"  edited="false"/>
	  			<odin:gridColumn  header="离退休类别" width="100" dataIndex="aic161b" editor="select" codeType="AIC161"/>
				<odin:gridColumn  header="离休时间" width="100" dataIndex="aic162b" />
	 			<odin:gridColumn  header="单位" width="100" dataIndex="aab004b" />
	  			<odin:gridColumn  header="险种类型"  width="100" dataIndex="aae140b" />
	  			<odin:gridColumn  header="待遇发放状态" width="100" dataIndex="aae116b" edited="false" editor="select" codeType="AAE116"/>
	  			<odin:gridColumn  header="养老金待遇水平" width="100" dataIndex="aic009b" edited="false"/>
	  			<odin:gridColumn  header="备注"  width="350"  dataIndex="xxzyb"  edited="false"/>
	  			<odin:gridColumn  header="部级人员id" width="100" hidden="true" dataIndex="aac001jzbub"  edited="false" />
	  			<odin:gridColumn  header="部级人员id" width="100" hidden="true" dataIndex="aac001jzb"  edited="false" />
				<odin:gridColumn  header="会商" width="100" hidden="true" dataIndex="hskwlsh"  edited="false" />
				<odin:gridColumn  header="交易日期" width="120" dataIndex="tradedate3"  edited="false" />
				<odin:gridColumn  header="轮询批次号" width="100" hidden="true" dataIndex="lxpchb"  edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</odin:tabCont>
	
	<odin:tabCont itemIndex="tab6" className="">
		<odin:groupBox title="查询数据">
   <table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut />
		<tr>
			<odin:textEdit property="aab001f" label="单位编码"></odin:textEdit>
			<odin:textEdit property="aab004f" label="名称"></odin:textEdit>
			<odin:select property="aab019f" label="单位类型" codeType="AAB019"></odin:select>
		</tr>
		<tr>
		    <odin:select property="hskwff" label="会商勘误" codeType="HSKW"></odin:select>
			<odin:select property="lxlxf" filter="aaa102 in('5000','5001','5002')" label="轮询类型" codeType="LXLX"></odin:select>
			
		</tr>
		<tr>
		<odin:dateEdit property="tradedatef" label="交易日期"></odin:dateEdit>
		<td><odin:button handler="ss" text="查询"></odin:button> </td>
		</tr>
	</table>
	</odin:groupBox>		
   		<odin:gridSelectColJs name="aab301f" codeType="AAA027_1" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab019f" codeType="AAB019" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab051f" codeType="AAB051" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="list6" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="750" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query" rowDbClick="showwin6">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aaz001f"/> 
	  			<odin:gridDataCol name="aab301f"/> 
				<odin:gridDataCol name="aab004f"/> 
				<odin:gridDataCol name="aab019f"/>
	  			<odin:gridDataCol name="aab051f"/>
  				<odin:gridDataCol name="xxzyf"/>
  				<odin:gridDataCol name="aac001jzbuf"/>
  				<odin:gridDataCol name="aac001jzf"/>
  				<odin:gridDataCol name="hskwlshf"/>
  				<odin:gridDataCol name="tradedate6"/>
			  	 <odin:gridDataCol name="lxpchf" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="业务系统编码" width="100" edited="false" dataIndex="aaz001f" />
	  			<odin:gridColumn  header="行政区划代码" width="100"  dataIndex="aab301f" editor="select" codeType="AAA027_1" edited="false"/>
				<odin:gridColumn  header="单位名称" width="60" dataIndex="aab004f"  edited="false"/>
	  			<odin:gridColumn  header="单位类型" width="100" dataIndex="aab019f" editor="select" codeType="AAB019" edited="false"/>
				<odin:gridColumn  header="单位状态" width="100" dataIndex="aab051f" editor="select" codeType="AAB051" edited="false"/>
	  			<odin:gridColumn  header="备注"  width="350"  dataIndex="xxzyf"  edited="false"/>
	  			<odin:gridColumn  header="部级人员id" width="100" hidden="true" dataIndex="aac001jzbuf"  edited="false" />
	  			<odin:gridColumn  header="部级人员id" width="100" hidden="true" dataIndex="aac001jzf"  edited="false" />
				<odin:gridColumn  header="会商" width="100" hidden="true" dataIndex="hskwlsh"  edited="false" />
				<odin:gridColumn  header="交易日期" width="120" dataIndex="tradedate6"  edited="false" />
				<odin:gridColumn  header="轮询批次号" width="100" hidden="true" dataIndex="lxpchf"  edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</odin:tabCont>
	
	<odin:tabCont itemIndex="tab4" className="">
		<odin:groupBox title="查询数据">
   <table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut />
		<tr>
			
			<odin:textEdit property="tyshxydm" label="统一社会信用代码"></odin:textEdit>
			<odin:select property="lxlxd" filter="aaa102 in('5000','5001','5002')" label="轮询类型" codeType="LXLX"></odin:select>
			
		</tr>
		<tr>
		<odin:dateEdit property="tradedatec" label="交易日期"></odin:dateEdit>
			<odin:select property="hskwd" label="会商勘误" codeType="HSKW"></odin:select>
			<td><odin:button handler="ssss" text="查询"></odin:button> </td>
		</tr>
	</table>
	</odin:groupBox>		
		<odin:gridWithPagingTool property="list4" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="750" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query" rowDbClick="showwin4">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="tyshxydm"/>
				<odin:gridDataCol name="dwmc"/> 
	  			<odin:gridDataCol name="dwlx"/> 
				<odin:gridDataCol name="dwclrq"/> 
				<odin:gridDataCol name="dwzczb"/>
	  			<odin:gridDataCol name="dwjyfw"/>
	  			<odin:gridDataCol name="dwdjjg"/>
	  			<odin:gridDataCol name="dwfzrq"/>
	  			<odin:gridDataCol name="dwjyzt"/>
	  			<odin:gridDataCol name="dwlxrdh"/>
	  			<odin:gridDataCol name="dwlxryx"/>
	  			<odin:gridDataCol name="dwzxsj"/>				
  				<odin:gridDataCol name="xxzyc"/>
  				<odin:gridDataCol name="aac001jzbuc"/>
  				<odin:gridDataCol name="aac001jzc"/>
  				<odin:gridDataCol name="hskwlshc"/>
  				<odin:gridDataCol name="tradedate4"/>
			  	 <odin:gridDataCol name="lxpchc" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="统一社会信用代码" width="100" edited="false" dataIndex="dwmc" />
				<odin:gridColumn  header="名称" width="100" edited="false" dataIndex="dwmc" />
	  			<odin:gridColumn  header="类型" width="100"  dataIndex="dwlx"  edited="false"/>
				<odin:gridColumn  header="成立日期" width="100" dataIndex="dwclrq"  edited="false"/>
	  			<odin:gridColumn  header="注册资本" width="100" dataIndex="dwzczb"  edited="false"/>
				<odin:gridColumn  header="经营范围" width="100" dataIndex="dwjyfw"  edited="false"/>
	  			<odin:gridColumn  header="登记机关" width="100" dataIndex="dwdjjg"  edited="false"/>
	  			<odin:gridColumn  header="发照日期" width="100" dataIndex="dwfzrq"  edited="false"/>
	  			<odin:gridColumn  header="经营状态" width="100" dataIndex="dwjyzt"  edited="false"/>
	  			<odin:gridColumn  header="联系人电话" width="100" dataIndex="dwlxrhm"  edited="false"/>
	  			<odin:gridColumn  header="联系人邮箱" width="100" dataIndex="dwlxryx" edited="false"/>
	  			<odin:gridColumn  header="注销时间" width="100" dataIndex="dwzxsj"  edited="false"/>
	  			<odin:gridColumn  header="备注"  width="350"  dataIndex="xxzyc"  edited="false"/>
	  			<odin:gridColumn  header="部级人员id" width="100" hidden="true" dataIndex="aac001jzbuc"  edited="false" />
	  			<odin:gridColumn  header="部级人员id" width="100" hidden="true" dataIndex="aac001jzc"  edited="false" />
				<odin:gridColumn  header="会商" width="100" hidden="true" dataIndex="hskwlshc"  edited="false" />
				<odin:gridColumn  header="交易日期" width="120" dataIndex="tradedate4"  edited="false" />
				<odin:gridColumn  header="轮询批次号" width="100" hidden="true" dataIndex="lxpchc"  edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</odin:tabCont>
	
	<odin:tabCont itemIndex="tab5" className="">
		<odin:groupBox title="查询数据">
   <table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut />
		<tr>
			<odin:textEdit property="bab010e" label="统一社会信用码"></odin:textEdit>
			<odin:textEdit property="aab004e" label="名称"></odin:textEdit>
			<odin:select property="aae140e" label="险种类型" codeType="AAE140"></odin:select>
		</tr>
		<tr>
			<odin:select property="hskwe" label="会商勘误" codeType="HSKW"></odin:select>
			<odin:select property="lxlxe" filter="aaa102 in('5000','5001','5002')" label="轮询类型" codeType="LXLX"></odin:select>
		</tr>
		<tr>
		<odin:dateEdit property="tradedatee" label="交易日期"></odin:dateEdit>
		<td><odin:button handler="sss" text="查询"></odin:button> </td>
		</tr>
	</table>
	</odin:groupBox>		
   	<odin:gridSelectColJs name="aab301e" codeType="AAA027_1" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae140e" codeType="AAE140" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab051e" codeType="AAB051" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="list5" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="750" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query" rowDbClick="showwin5">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="bab010e"/> 
	  			<odin:gridDataCol name="aab301e"/> 
				<odin:gridDataCol name="aab004e"/> 
				<odin:gridDataCol name="aae140e"/>
	  			<odin:gridDataCol name="aab051e"/>
	  			<odin:gridDataCol name="aab050e"/>
  				<odin:gridDataCol name="xxzye"/>
  				<odin:gridDataCol name="aac001jzbue"/>
  				<odin:gridDataCol name="aac001jze"/>
  				<odin:gridDataCol name="hskwlshe"/>
  				<odin:gridDataCol name="tradedate5"/>
			  	 <odin:gridDataCol name="lxpche" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="统一社会信用代码" width="100" edited="false" dataIndex="bab010e" />
	  			<odin:gridColumn  header="行政区划代码" width="100"  dataIndex="aab301e" editor="select" codeType="AAA027_1" edited="false"/>
				<odin:gridColumn  header="单位名称" width="100" dataIndex="aab004e"  edited="false"/>
	  			<odin:gridColumn  header="险种" width="100" dataIndex="aae140e" editor="select" codeType="AAE140" edited="false"/>
				<odin:gridColumn  header="参保状态" width="100" dataIndex="aab051e" editor="select" codeType="AAB051" edited="false"/>
	  			<odin:gridColumn  header="参保时间" width="60" dataIndex="aab050e"  edited="false"/>
	  			<odin:gridColumn  header="备注"  width="350"  dataIndex="xxzye"  edited="false"/>
	  			<odin:gridColumn  header="部级人员id" width="100" hidden="true" dataIndex="aac001jzbue"  edited="false" />
	  			<odin:gridColumn  header="部级人员id" width="100" hidden="true" dataIndex="aac001jze"  edited="false" />
				<odin:gridColumn  header="会商" width="100" hidden="true" dataIndex="hskwlshe"  edited="false" />
				<odin:gridColumn  header="交易日期" width="120" dataIndex="tradedate5"  edited="false" />
				<odin:gridColumn  header="轮询批次号" width="100" hidden="true" dataIndex="lxpche"  edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</odin:tabCont>
	
</odin:tab> 
</form>  
</odin:base>
</body>
</html>

