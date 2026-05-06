<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<script type="text/javascript" src="ArchivesQuery.js"></script>
<script type="text/javascript" src="retrieveArchivesStub.js"></script>
<script type="text/javascript" src="retriveAac001Stub.js"></script>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业综合查询</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:tab id="tab" width="100%" height="470" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="人员基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="历史发放信息" id="tab2"></odin:tabItem>
       <odin:tabItem title="失业登记信息" id="tab3"></odin:tabItem>
       <odin:tabItem title="失业核定信息" id="tab4" isLast="true"></odin:tabItem>
   </odin:tabModel>
   <odin:tabCont itemIndex="tab1" className="tab">
<table>
	<tr> 
		<odin:textEdit property="search" label="失业证号" onchange="retrivePersonInfo()"></odin:textEdit>
	</tr>
</table>
<tags:BasicEmpInfo  onPersonSelected="retriveInfo" />
<div id="btnToolBarDiv" style="height:0" ></div>
<odin:groupBox title="人员信息">
 			<table  width="100%">
			<odin:tabLayOut/>
	   	<tr>
	   	 	<tags:BasicCorpInfoSimple inputWidth="150" dispWidth="237" required="false"/>
	     	<odin:textEdit property="ejc001" label="失业证号"  readonly="true" width="150"/>
	   	</tr>		   	
	   	<tr> 
	   		<odin:select property="aae116" label="待遇发放状态" codeType="aae116" readonly="true" width="150"/>
			<odin:dateEdit property="eae007" label="领取开始年月" format="Ym"  readonly="true" width="150"/>
			<odin:dateEdit property="eae008" label="领取结束年月" format="Ym" readonly="true" width="150"/> 				            
	   	</tr>
		<tr>
			<odin:textEdit property="ajc151" label="失业金" readonly="true" width="150"/>
			<odin:textEdit property="ajc076" label="医疗补助金" readonly="true" width="150"/>
			<odin:textEdit property="ajc097" label="享受月数" readonly="true" width="150"/>			
		</tr>
		 <tr>
            <odin:select   property="aac011"   label="文化程度" codeType="AAC011" width="150"   readonly="true"/>
 			<odin:select   property="aac005" label="民族"   codeType="AAC005"  value="01"   width="150"  readonly="true"/>	
 			<odin:select   property="aac033"  label="政治面貌"  codeType="AAC033" width="150"  readonly="true"/>  		     
        </tr>

	    <tr> 
	    	<odin:select property="aae145"  codeType="aae145" label="支付方式"  readonly="true" width="150"/>      
	       	<odin:select property="aae008"  codeType="aae008" label="发放银行" readonly="true" width="150"/> 
	       	<odin:textEdit property="aae010" label="银行账号" width="150" readonly="true"/>		       	
	   	</tr>
	   	
	   	
	   	<tr>  

        	<odin:select property="eab036" label="所属镇/街道" codeType="EAB036" readonly="true" width="150"/>
			<odin:textEdit property="aae006" label="联系地址" readonly="true" width="409"   colspan="4" />        	 
    
		   	 
        </tr>
	   	<tr>
	   		<odin:textEdit property="aae005" label="联系电话" readonly="true" width="150"/>
	   		<odin:select property="ejc015" label="是否新居民" codeType="EJC015" width="150"  readonly="true"/>	
	   		<odin:textEdit property="aae013" label="备注"  width="150" readonly="true" readonly="true"/>
	   	</tr>	   	
	   	<tr>	
	   	        					   		
		   
	   	</tr>
	</table>
</odin:groupBox>
		<odin:hidden property="aac001"/>

<table width="100%">
	<tr>
		<td width="750" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
</table>

   </odin:tabCont>
   <odin:tabCont itemIndex="tab2" className="">		
   		<Iframe id="frame2" width="100%" height="100%" scrolling="auto" frameborder="0"></Iframe>	
   </odin:tabCont>
   <odin:tabCont itemIndex="tab3" className="">
   		<Iframe id="frame3" width="100%" height="100%" scrolling="auto" frameborder="0" ></Iframe>	
   </odin:tabCont> 
   <odin:tabCont itemIndex="tab4" className="">
   		<Iframe id="frame4" width="100%" height="100%" scrolling="auto" frameborder="0" ></Iframe>	
   </odin:tabCont> 
</odin:tab> 
<script>
	Ext.onReady(function(){		
		var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
</script>
</odin:base>
</body>
</html>

