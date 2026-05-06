<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>新增</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<script type="text/javascript" src="NewInsured.js"></script>
<script type="text/javascript" src="checkPersonBatchInsureInfoStub.js"></script>
<script type="text/javascript" src="checkPersonBatchInsureInfo2Stub.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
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
	<odin:buttonForToolBar  text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:form  action="/com/insigma/siis/local/module/retireesocializemanage/newadd/SaveAction.do?method=save" method="post">
        <tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys" onPersonCleared=""/>
        <div id="specificinfo">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
				<odin:hidden property="aac001" />
				<odin:hidden property="aac003" />
				<odin:hidden property="aae135" />
				<odin:hidden property="type1" /> <!--后台区分单个人员新增 0不是 1 是-->
				<odin:hidden property="type2" /><!--后台区分批量新增 0不是 1 是-->
				<odin:hidden property="type3" /><!--后台区分家庭人员批量 0不是 1 是-->
			   <odin:tabLayOut />
			   <tr>
				    <odin:select property="ifa001" label="政治面貌" codeType="IFA001" />
					<odin:select property="ifa002" label="文化程度" codeType="IFA002" />
					<odin:select property="ifa003" label="健康状况" codeType="IFA003" />
				</tr>
				<tr>
					<odin:textEdit property="aae007" label="邮编" />
					<odin:textEdit property="aae006" label="常年居住地" maxlength="100" size=""  colspan="4" required="true"/>
				</tr>	
				<tr>
				    <odin:textEdit property="aae005" label="联系电话" required="true"/>
					<odin:select property="eab009" label="所在镇街道" codeType="EAB009" filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,109,201,202,201,203,204,40,50)" onchange="getEab030" />
					<odin:select property="eab030" label="所在村社区" codeType="EAB030" />
				</tr>   
				<tr>
				    <odin:select property="ifa004" label="人事档案存放" codeType="IFA004" />
					<odin:textEdit property="ifa006" label="档案存放部门" maxlength="100" size=""  colspan="4" />
				</tr> 	
				<tr>
				    <odin:textEdit property="ifa005" label="特长或兴趣爱好"  />
					<odin:select property="ifa007" label="退休后目前发挥作用" codeType="IFA007" />
					<odin:select property="ifa008" label="特殊人员情况" codeType="IFA008" />
				</tr>	
				<tr>
				    <odin:textEdit property="ifa010" label="户籍地址" maxlength="100" size=""  colspan="4" required="true"/>
				</tr>	   		      		   
			</table>
		</div>
		
		<div id="daoru">
		<table>
			<tr>
				<td>
				<odin:select property="eab0092" label="镇街道" codeType="EAB009" filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,109,201,202,201,203,204,40,50)"></odin:select>
				</td>
				<td>
				<odin:button handler="aaa" text="导入标准说明" />
				</td>
				<td>
				<odin:button handler="otpExcel" text="下载模板" />
				</td>
			</tr>	
		</table>
		
		<odin:groupBox title="盘片导入(盘片格式 <姓名><身份证><政治面貌><文化程度><健康状况><常年居住地><邮编><联系电话><所在村社区><人事档案存放><特长技能或兴趣爱好><档案存放部门><退休后目前发挥><特殊人员情况><户籍地址>)" >
				<table  border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				   </tr>
				   <tr>
				  
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
   	 <odin:toolBar property="myToolBar1">
						<odin:fill></odin:fill> 
			 			<odin:separator /> 
						<odin:buttonForToolBar text="审查" handler="queryinfo" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>		
   	<odin:gridSelectColJs name="aac003" codeType="AAC003"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aae135" codeType="AAE135"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa001" codeType="IFA001"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa002" codeType="IFA002"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa003" codeType="IFA003"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aac006" codeType="AAC006"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aac007" codeType="AAC007"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aae005" codeType="AAE005"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="eab030" codeType="EAB030"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa004" codeType="IFA004"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa005" codeType="IFA005"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa006" codeType="IFA006"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa007" codeType="IFA007"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa008" codeType="IFA008"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa010" codeType="IFA010"></odin:gridSelectColJs>
   
	<odin:editgrid  property="grid1" topBarId="myToolBar1" title="导入信息"  width="765" height="400" autoFill="false" >
		<odin:gridDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="temp"/>
		  <odin:gridDataCol name="aac001" />
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aae135" />
		  <odin:gridDataCol name="ifa001"/>
		  <odin:gridDataCol name="ifa002"/>
		  <odin:gridDataCol name="ifa003"/>
		  <odin:gridDataCol name="aae006"/>
		  <odin:gridDataCol name="aae007"/>
		  <odin:gridDataCol name="aae005"/>
		  <odin:gridDataCol name="eab030"/>
		  <odin:gridDataCol name="ifa004"/>
		  <odin:gridDataCol name="ifa005"/>
		  <odin:gridDataCol name="ifa006"/>
		  <odin:gridDataCol name="ifa007"/>
		  <odin:gridDataCol name="ifa008"/>
		  <odin:gridDataCol name="ifa010"/>
		  <odin:gridDataCol name="cwxx" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn header="selectall" gridName="grid1"   dataIndex="check" width="40"  editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="标记"  dataIndex="temp" hidden="true"/>
		  <odin:gridColumn  header="人员ID"  dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="姓名"  dataIndex="aac003"  editor="text" edited="false" width="60"/>
		  <odin:gridColumn  header="身份证"  dataIndex="aae135"  editor="text" edited="false" width="140"/>
		  <odin:gridColumn  header="政治面貌"  dataIndex="ifa001" codeType="IFA001" editor="select" edited="true" width="80"/>
		  <odin:gridColumn  header="文化程度"  dataIndex="ifa002" codeType="IFA002" editor="select" edited="true" width="80"/>
		  <odin:gridColumn  header="健康状况"  dataIndex="ifa003" codeType="IFA003" editor="select" edited="true" width="80"/>
		  <odin:gridColumn  header="常年居住地"  dataIndex="aae006"  editor="text" edited="true" width="80"/>
		  <odin:gridColumn  header="邮编"  dataIndex="aae007"  editor="text" edited="true" width="80"/>
		  <odin:gridColumn  header="联系电话"  dataIndex="aae005"  editor="text" edited="true" width="80"/>
		  <odin:gridColumn  header="所在村社区"  dataIndex="eab030" codeType="EAB030" editor="select" edited="true" width="80" />
		  <odin:gridColumn  header="人事档案存放"  dataIndex="ifa004" codeType="IFA004" editor="select" edited="true" width="80"/>
		  <odin:gridColumn  header="特长技能或兴趣爱好"  dataIndex="ifa005"  editor="text" edited="true" width="80"/>
		  <odin:gridColumn  header="档案存放部门"  dataIndex="ifa006"  editor="text" edited="true" width="80"/>
		  <odin:gridColumn  header="退休后目前发挥"  dataIndex="ifa007" codeType="IFA007" editor="select" edited="true" width="80"/>
		  <odin:gridColumn  header="特殊人员情况"  dataIndex="ifa008" codeType="IFA008" editor="select" edited="true" width="80"/>
		  <odin:gridColumn  header="户籍地址"  dataIndex="ifa010"  editor="text" edited="true" width="80"/>
		  <odin:gridColumn  header="错误信息" dataIndex="cwxx"  width="160" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid> 
		</div>
		
		<div id="daoru2">
		<table>
			<tr>
				<td>
				<odin:button handler="bbb" text="导入标准说明" />
				</td>
				<td>
				<odin:button handler="otpExcel2" text="下载模板" />
				</td>
			</tr>	
		</table>
		
		<odin:groupBox title="盘片导入(盘片格式 <姓名><身份证><家庭人员姓名><家庭人员身份证><关系><退休或现工作单位><目前状况><健康状况><联系电话><邮编><家庭详细地址>)" >
				<table  border="0" id="yw3" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				   </tr>
				   <tr>
				  
				     <td><input type="file" id="upfile2" name="upfile2" size="70" onchange="excuteExcel2()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
   	 <odin:toolBar property="myToolBar1">
						<odin:fill></odin:fill> 
			 			<odin:separator /> 
						<odin:buttonForToolBar text="审查" handler="queryinfo2" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>		
   	<odin:gridSelectColJs name="aac003" codeType="AAC003"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aae135" codeType="AAE135"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aaa156" codeType="AAA156"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa012" codeType="IFA012"></odin:gridSelectColJs>
   	
   
	<odin:editgrid  property="grid2" topBarId="myToolBar1" title="导入信息"  width="765" height="400" autoFill="false" >
		<odin:gridDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="temp"/>
		  <odin:gridDataCol name="aac001" />
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aae135" />
		 
		  <odin:gridDataCol name="aac0012" />
		  <odin:gridDataCol name="aac0032"/>
		  <odin:gridDataCol name="aae1352" />
		  
		  <odin:gridDataCol name="aaa156" />
		  <odin:gridDataCol name="ifa011" />
		  <odin:gridDataCol name="ifa012" />
		  <odin:gridDataCol name="ifa003" />
		  <odin:gridDataCol name="aae005" />
		  <odin:gridDataCol name="aae007" />
		  <odin:gridDataCol name="ifa013" />

		  <odin:gridDataCol name="cwxx" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn header="selectall" gridName="grid2"   dataIndex="check" width="40"  editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="标记"  dataIndex="temp" hidden="true"/>
		  <odin:gridColumn  header="人员ID"  dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="姓名"  dataIndex="aac003"  editor="text" edited="false" width="60"/>
		  <odin:gridColumn  header="身份证"  dataIndex="aae135"  editor="text" edited="false" width="140"/>
		 
		  <odin:gridColumn  header="家庭人员ID"  dataIndex="aac0012" hidden="true"/>
		  <odin:gridColumn  header="家庭人员姓名"  dataIndex="aac0032"  editor="text" edited="false" width="60"/>
		  <odin:gridColumn  header="家庭人员身份证"  dataIndex="aae1352"  editor="text" edited="false" width="140"/>
		  
		  <odin:gridColumn  header="关系"  dataIndex="aaa156"  editor="select" codeType="AAA156" edited="true" width="140"/>
		  <odin:gridColumn  header="退休或现工作单位"  dataIndex="ifa011"  editor="text" edited="true" width="140"/>
		  <odin:gridColumn  header="目前状况"  dataIndex="ifa012"  editor="select" codeType="IFA012" edited="true" width="140"/>
		  <odin:gridColumn  header="健康状况"  dataIndex="ifa003"  editor="text" edited="true" width="140"/>
		  <odin:gridColumn  header="联系电话"  dataIndex="aae005"  editor="text" edited="true" width="140"/>
		  <odin:gridColumn  header="邮编"  dataIndex="aae007"  editor="text" edited="true" width="140"/>
		  <odin:gridColumn  header="家庭详细地址"  dataIndex="ifa013"  editor="text" edited="true" width="140"/>

		  <odin:gridColumn  header="错误信息" dataIndex="cwxx"  width="160" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid> 
		</div>
		
		<odin:groupBoxNew contentEl="specificinfo" property="mygroupBox1" title="镇、街道信息" collapsible="true"></odin:groupBoxNew>
		<odin:groupBoxNew contentEl="daoru" property="mygroupBox2" title="人员批量导入" collapsible="true"></odin:groupBoxNew>
 		<odin:groupBoxNew contentEl="daoru2" property="mygroupBox2" title="家庭人员批量导入" collapsible="true"></odin:groupBoxNew>
 	

</odin:form>	
</odin:base>
<script>
	Ext.onReady(function(){
	
	});
</script>
<iframe id="downloadURL" height="0" width="0" src=""></iframe>
</body>
</html>
<tags:SysCalControl/>

