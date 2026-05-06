<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<script type="text/javascript" src="retrieveArchivesStub.js"></script>
<script type="text/javascript" src="ArchivesQuery.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>供养综合查询</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:tab id="tab" width="100%" height="750" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="救助人员基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="历史发放明细" id="tab2"></odin:tabItem>
       <odin:tabItem title="死亡人员信息" id="tab3" isLast="true"></odin:tabItem>
   </odin:tabModel>
   <odin:tabCont itemIndex="tab1" className="tab">
<tags:BasicEmpInfo  onPersonSelected="retriveInfo" />
<div id="btnToolBarDiv" style="height:0" ></div>
<odin:groupBox title="救助人员信息">
 			<table align="center" width="100%">
			<odin:tabLayOut/>
	   	<tr>
	   	 	<tags:BasicCorpInfoSimple  dispWidth="254" />
	     	<odin:select property="aae140" label="险种类型" codeType="aae140"   readonly="true" />
	   	</tr>
 				<tr> 
  				<odin:select property="eac049" label="供养类型" codeType="eac049" readonly="true"/>
   				<odin:select property="aae144" label="供养关系" codeType="aae144" readonly="true"/>
   				<odin:select property="aic333" label="孤寡标志" codeType="aic333" readonly="true"/>    
 				</tr>		   	
	   	<tr> 
	   		<odin:textEdit property="eac050" label="供养费" readonly="true"/>
	   		<odin:select property="aae116" label="待遇发放状态" codeType="aae116" readonly="true"/>
			<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym"  readonly="true"/> 				            
	   	</tr>
	   	<tr>
			<odin:textEdit property="eaz049" label="异地开户银行账号" readonly="true"/>
			<odin:textEdit property="aae009" label="银行账户名称" readonly="true"/>
			<odin:dateEdit property="eae008" label="待遇享受结束年月" format="Ym" readonly="true"/>	   		
	   	</tr>
	    <tr> 
	    	<odin:select property="aae145"  codeType="aae145" label="支付方式"  readonly="true"/>      
	       	<odin:select property="aae008"  codeType="aae008" label="发放银行" readonly="true"/> 
	       	<odin:textEdit property="aae010" label="银行账号" readonly="true"/>		       	
	   	</tr>
	   	<tr>	
	   		<odin:textEdit property="eac014" label="收款人姓名" readonly="true"/>
	   		<odin:textEdit property="eac016" label="收款人邮政编码" readonly="true"/>		   		
		   	<odin:textEdit property="eac015" label="收款人联系地址"  readonly="true"/>
	   	</tr>
	   	<tr>	
	   		<odin:textEdit property="aae007" label="收件人邮编" />	   					   		
		   	<odin:textEdit property="aae006" label="收件人地址" colspan="4" readonly="true"/>
	   	</tr>
	   	<tr style="none">
	   		<odin:hidden property="aae005" />
	   		<odin:hidden property="eac101" />
	   		
	   	</tr>	   	
	   	<tr>
	   		<odin:textEdit property="eje003" label="精简前工作" />	   					   		
		   	<odin:textEdit property="aae013" label="备注" colspan="4" readonly="true"/>
	   	</tr>
	</table>
</odin:groupBox>
		<odin:hidden property="aac001"/>
 		<odin:hidden property="ekc002"/>
 		<odin:hidden property="aic166"/>
 		<odin:hidden property="aic167"/>
<table width="100%">
	<tr>
		<td width="750" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
</table>

<odin:grid property="gridItem" applyTo="grid1" title="待遇信息" width="785" height="960">
<odin:gridDataModel>
  <odin:gridDataCol name="hz" /> 
  <odin:gridDataCol name="aae041" />
  <odin:gridDataCol name="aae042" />
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" />   
  <odin:gridDataCol name="aae019" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="项目代码" dataIndex="aaa036" width="100"/>
  <odin:gridColumn  header="项目名称" dataIndex="aaa037" width="150"/>
  <odin:gridColumn  header="开始年月" dataIndex="aae041" width="80"/>
  <odin:gridColumn  header="结束年月" dataIndex="aae042" width="80"/>
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" width="150" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>
   </odin:tabCont>
   <odin:tabCont itemIndex="tab2" className="">		
   		<Iframe id="frame2" width="100%" height="100%" scrolling="auto" frameborder="0"></Iframe>	
   </odin:tabCont>
   <odin:tabCont itemIndex="tab3" className="">
   		<Iframe id="frame3" width="100%" height="100%" scrolling="auto" frameborder="0" ></Iframe>	
   </odin:tabCont>  
</odin:tab> 
<tags:SysParam/>
</odin:base>
</body>
</html>

