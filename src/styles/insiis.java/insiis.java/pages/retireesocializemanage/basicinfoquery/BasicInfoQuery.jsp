<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休人员基本信息</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<script type="text/javascript" src="BasicInfoQuery.js"></script>
<script type="text/javascript" src="getIc10Stub.js"></script>
<script type="text/javascript" src="getIf01Stub.js"></script>
<script type="text/javascript" src="getIf02s_2Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/applyespecially/queryItemStub.js"></script>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<u>Q</u>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:form  action="/com/insigma/siis/local/module/retireesocializemanage/basicinfoquery/SaveAction.do?method=save" method="post">
        <tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys" onPersonCleared=""/>
        <div id="basicinfo">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			    <odin:hidden property="aac001"/>
				<odin:hidden property="aac003"/>
				<odin:hidden property="aac004"/>
				<odin:hidden property="aae135"/>
				<odin:hidden property="aac006"/>
			   
				<tr>
			   	 	<tags:BasicCorpInfoSimple dispWidth="250" />
			     	<odin:select property="eae003" label="待遇类别" codeType="eae003" size="20" readonly="true" />
			   	</tr>
   				<tr> 
	   				<odin:select property="aic161"  codeType="aic161" label="离退休类别"  size="20" readonly="true" />
     				<odin:dateEdit property="aic162" label="退休时间"   size="20" readonly="true"/> 
     				<odin:dateEdit property="eae007" label="待遇开始年月"  size="20" format="Ym"  readonly="true"/>   
   				</tr>
   				<tr>
   					<td colspan="2"><table><tr>
	   				<odin:hidden property="eic022"/>	
	   				<odin:textEdit property="eic022y" label="累计缴费年限" width="50" readonly="true"/>
	   				<odin:textEdit property="eic022m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="aae200" />
	   				<odin:textEdit property="aae200y" label="视同缴费年限" width="50" readonly="true"/>
	   				<odin:textEdit property="aae200m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>   				 
	   				<odin:hidden property="aae201" />
	   				<td colspan="2"><table><tr>
	   				<odin:textEdit property="aae201y" label="实际缴费年限"  width="50" readonly="true"/>
	   				<odin:textEdit property="aae201m" label="&nbsp年"  width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
   				</tr>
   				
			   	<tr>    	   
					<odin:select property="aae116" codeType="aae116" label="待遇发放状态"  size="20"  readonly="true"/>
			        <odin:textEdit property="aae006" label="家庭地址" size="78" colspan="4" readonly="true"/>		
				
			   	</tr>
			   	<tr>
			        <odin:textEdit property="aae007" label="邮政编码" size="23" readonly="true"/>	   	 		   	 		
			       	<odin:textEdit property="aae005" label="联系电话" size="23" readonly="true"/>       	
			   </tr>	
   				<tr>
					<odin:dateEdit property="aae030" label="征地时间"  format="Ym" readonly="true"/>
					<odin:dateEdit property="aae031" label="—----"  format="Ym" readonly="true"/>

   				</tr>
			</table>
		</div>
        <div id="specificinfo">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
				    <odin:select property="ifa001" label="政治面貌" codeType="IFA001" readonly="true"/>
					<odin:select property="ifa002" label="文化程度" codeType="IFA002" readonly="true"/>
					<odin:select property="ifa003" label="健康状况" codeType="IFA003" readonly="true"/>
				</tr>
				<tr>
					<odin:textEdit property="aae0072" label="邮编" readonly="true"/>
					<odin:textEdit property="aae0062" label="常年居住地" maxlength="100" size="" readonly="true" colspan="4" />
				</tr>	
				<tr>
				    <odin:textEdit property="aae0052" label="联系电话" readonly="true"/>
					<odin:select property="eab009" label="所在镇街道" codeType="EAB009" filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,109,201,202,201,203,204,40,50)" readonly="true"/>
					<odin:select property="eab030" label="所在村社区" codeType="EAB030" readonly="true"/>
				</tr>   
				<tr>
				    <odin:select property="ifa004" label="人事档案存放" codeType="IFA004" readonly="true"/>
					<odin:textEdit property="ifa006" label="档案存放部门" maxlength="100" size="" readonly="true" colspan="4" />
				</tr> 	
				<tr>
				    <odin:textEdit property="ifa005" label="特长或兴趣爱好"  readonly="true"/>
					<odin:select property="ifa007" label="退休后目前发挥作用" codeType="IFA007" readonly="true"/>
					<odin:select property="ifa008" label="特殊人员情况" codeType="IFA008" readonly="true"/>
				</tr>		   		      		   
			</table>
		</div>
		
		<div id="faimlyinfo">
			 <odin:toolBar property="myToolBar1">
			 			<odin:fill></odin:fill> 
			 			<odin:separator /> 
						<odin:buttonForToolBar text="增加" handler="add1" ></odin:buttonForToolBar> 
						<odin:separator />
						<odin:buttonForToolBar text="减少" handler="reduce1" ></odin:buttonForToolBar> 
						<odin:separator />
						<odin:buttonForToolBar text="编辑" handler="edit1" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>		
	
	<odin:gridSelectColJs name="aac003" codeType="AAC003"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aac006" codeType="AAC006"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aae005" codeType="AAE005"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aaa156" codeType="AAA156"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa011" codeType="IFA011"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa012" codeType="IFA012"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa003" codeType="IFA003"></odin:gridSelectColJs>
	<odin:editgrid property="grid1" title="配偶情况" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar1"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="765" height="200" pageSize="300" autoFill="false">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="sign"/>
		  <odin:gridDataCol name="aac001_2" />
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aac006" />
		  <odin:gridDataCol name="aae005"/>
		  <odin:gridDataCol name="aae007"/>
		  <odin:gridDataCol name="ifa011"/>
		  <odin:gridDataCol name="ifa012"/>
		  <odin:gridDataCol name="ifa013"/>
		  <odin:gridDataCol name="ifa003" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
		 <odin:gridColumn header="selectall" gridName="grid1"   dataIndex="check" width="40"  editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="标记"  dataIndex="sign" hidden="true"/>  <!--该标记用于修改,记录的标记 0 不变 1增加 2修改-->
		  <odin:gridColumn  header="人员ID"  dataIndex="aac001_2" hidden="true"/>
		  <odin:gridColumn  header="姓名"  dataIndex="aac003"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="关系"  dataIndex="aaa156" codeType="AAA156" editor="select" edited="false" width="80"/>
		  <odin:gridColumn  header="联系电话"  dataIndex="aae005"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="邮编"  dataIndex="aae007"  width="80" hidden="true"/>
		  <odin:gridColumn  header="现工作单位"  dataIndex="ifa011"  editor="text" edited="false" width="120"/>
		  <odin:gridColumn  header="目前状况"  dataIndex="ifa012" codeType="IFA012" editor="select" edited="false" width="80"/>
		  <odin:gridColumn  header="家庭详细地址"  dataIndex="ifa013" hidden="true"/>
		  <odin:gridColumn  header="健康状况" dataIndex="ifa003" codeType="IFA003"  editor="select" edited="false" width="90" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid>
	
		 
			 <odin:toolBar property="myToolBar2">
						<odin:fill></odin:fill> 
			 			<odin:separator /> 
						<odin:buttonForToolBar text="增加" handler="add2" ></odin:buttonForToolBar> 
						<odin:separator />
						<odin:buttonForToolBar text="减少" handler="reduce2" ></odin:buttonForToolBar> 
						<odin:separator />
						<odin:buttonForToolBar text="编辑" handler="edit2" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>				
	<odin:gridSelectColJs name="aac003" codeType="AAC003"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aaa156" codeType="AAA156"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa011" codeType="IFA011"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa013" codeType="IFA013"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aae005" codeType="AAE005"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aae007" codeType="AAE007"></odin:gridSelectColJs>
	<odin:editgrid property="grid2" title="家庭其他成员信息" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar2"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="765" height="200" pageSize="300" autoFill="false">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="sign"/>
		  <odin:gridDataCol name="aac001_2" />
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aaa156" />
		  <odin:gridDataCol name="ifa011"/>
		  <odin:gridDataCol name="ifa012"/>
		  <odin:gridDataCol name="ifa003"/>
		  <odin:gridDataCol name="ifa013"/>
		  <odin:gridDataCol name="aae005"/>
		  <odin:gridDataCol name="aae007" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
		 <odin:gridColumn header="selectall" gridName="grid2"   dataIndex="check" width="40"  editor="checkbox" edited="true"/>
		    <odin:gridColumn  header="标记"  dataIndex="sign" hidden="true"/>  <!--该标记用于修改,记录的标记 0 不变 1增加 2修改-->
		  <odin:gridColumn  header="人员ID"  dataIndex="aac001_2" hidden="true"/>
		  <odin:gridColumn  header="姓名"  dataIndex="aac003"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="关系"  dataIndex="aaa156" codeType="AAA156" editor="select" edited="false" width="80"/>
		  <odin:gridColumn  header="现工作单位"  dataIndex="ifa011"  editor="text" edited="false" width="120"/>
		  <odin:gridColumn  header="目前状况"  dataIndex="ifa012"  hidden="true"/>
		  <odin:gridColumn  header="健康状况"  dataIndex="ifa003"  hidden="true"/>
		  <odin:gridColumn  header="家庭详细地址"  dataIndex="ifa013"  editor="text" edited="false" width="180"/>
		  <odin:gridColumn  header="联系电话"  dataIndex="aae005"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="邮编" dataIndex="aae007"  editor="select" edited="true"  width="90" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		
		
		
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid>
		</div>
		
		<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox1" title="社保待遇信息" collapsible="true"></odin:groupBoxNew>
		<odin:groupBoxNew contentEl="specificinfo" property="mygroupBox2" title="镇、街道信息" collapsible="true"></odin:groupBoxNew>
		<odin:groupBoxNew contentEl="faimlyinfo" property="mygroupBox3" title="家庭情况" collapsible="true"></odin:groupBoxNew>
 

</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
<!--	    Ext.getCmp('mygroupBox2').show();-->
<!--	    Ext.getCmp('mygroupBox1').show();-->
<!--	    document.all.aac001.value='<%=request.getParameter("aac001")%>';-->
<!--	    var aac001=document.all.aac001.value;-->
<!--	    if(aac001!="null"&&aac001!=""){-->
<!--			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',-->
<!--			                   {'personId':aac001},-->
<!--			                   intelligentSearch_setPersonDetails,-->
<!--			                   null);-->
<!--	    }-->
<!--		getMedicalYearPara(getMedicalYearParaSuccess,getMedicalYearParaFail);	-->
	});
</script>
</body>
</html>
<tags:SysCalControl/>

