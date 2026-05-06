<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>缴费信息下载</title>
<odin:head/>


<script type="text/javascript" src="getAc43ListStub.js"></script>
<script type="text/javascript" src="saveDy0010ByAac001Stub.js"></script>
<script type="text/javascript" src="getDy0010RetListStub.js"></script>
<script type="text/javascript" src="downloadCollection.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/bzddownload/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区" />
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="提交下载任务(<u>D</S>)" handler="download" iconCls="iconToolBarBtnAdd" /> 
	<odin:buttonForToolBar text="查询下载记录(<u>Q</u>)"  handler="query" iconCls="iconToolBarBtnQuery"  />
	<odin:buttonForToolBar text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true" />
</odin:toolBar>	


<odin:tab id="tab" width="100%" height="550" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="省系统下载缴费信息" id="tab2" isLast="true"></odin:tabItem>	
   </odin:tabModel> 
   <odin:tabCont itemIndex="tab1" className="tab1">
       <tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
      
   	   <table width="98%" align="center" >      
	   	 <tr>
			<td>
			   <odin:groupBox title="基本信息" >
				   <table width="100%"  cellpadding="0" cellspacing="0" >
				   		<odin:tabLayOut/>
				   		<tr>
							<odin:hidden property="aac001" />
							<odin:textEdit property="aae135" label="证件号码" maxlength="18" readonly="true"/>
							<odin:textEdit property="aac003" label="姓名" maxlength="50" readonly="true"/>
							<odin:select property="aaa029" label="证件类型"  readonly="true" codeType="AAA029" />
						</tr>
						<tr>
							<odin:select property="aac004" label="性别"  readonly="true" codeType="AAC004" />						
							<odin:select property="aac005" label="民族"  readonly="true" codeType="AAC005" />
							<odin:select property="aac012" label="个人身份" readonly="true" codeType="AAC012" />
						</tr>   		
				    </table>
				</odin:groupBox>
			</td>
		 </tr>
		 <tr>
			<td>
				<odin:gridSelectColJs name="aae078" codeType="aae078" ></odin:gridSelectColJs> 
		   		<odin:gridSelectColJs name="aaa115" codeType="aaa115" ></odin:gridSelectColJs> 
		   		<odin:editgrid  property="grid1" title="本地系统缴费信息" autoFill="false"  width="773" height="300" >
					<odin:gridJsonDataModel>
					  	<odin:gridDataCol name="aae002"/>
					  	<odin:gridDataCol name="aae003"/>	
					  	<odin:gridDataCol name="aae078"/>
					  	<odin:gridDataCol name="aic020"/>
					  	<odin:gridDataCol name="eac003"/>
					  	<odin:gridDataCol name="aae058"/>
					  	<odin:gridDataCol name="aae020"/>
					  	<odin:gridDataCol name="aae022"/>
					  	<odin:gridDataCol name="aae021"/>
					  	<odin:gridDataCol name="aae023"/>	
					  	<odin:gridDataCol name="aaa115"/>
					  	<odin:gridDataCol name="aae079s" isLast="true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>	
				    	<odin:gridRowNumColumn />
						<odin:gridColumn  header="应缴年月" dataIndex="aae003" edited="false" width="60"/>
						<odin:gridColumn  header="费款所属期" dataIndex="aae002" edited="false" width="90"/>
					  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="80" editor="select" codeType="aae078" edited="false"/>
				        <odin:gridColumn  header="缴费基数" dataIndex="aic020" width="100" edited="false"/>
				        <odin:gridColumn  header="缴费月数" dataIndex="eac003" width="60"/>
				        <odin:gridColumn  header="总金额" dataIndex="aae058" width="60"/>
					  	<odin:gridColumn  header="单位应缴金额" dataIndex="aae020" width="90"/>
					  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" width="90"/>
					  	<odin:gridColumn  header="单位应缴划账户金额" dataIndex="aae021" width="120"/> 	
					  	<odin:gridColumn  header="个人应缴划账金额" dataIndex="aae023" width="110"/>
					  	<odin:gridColumn  header="应缴类型" dataIndex="aaa115" width="80" codeType="aaa115" editor="select" edited="false"/>
					  	<odin:gridColumn  header="到账年月" dataIndex="aae079s" width="80" isLast="true"/>
					</odin:gridColumnModel>
					<odin:gridJsonData>{data:[]}</odin:gridJsonData>
				</odin:editgrid>	
			</td>
		 </tr>
	   </table>
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab2" className="">		
   		<table width="98%" align="center" >      
			<tr>
			<td>
				<odin:gridSelectColJs name="aae078" codeType="aae078" ></odin:gridSelectColJs> 
		   		<odin:gridSelectColJs name="baa115" codeType="baa115" ></odin:gridSelectColJs> 
		   		<odin:editgrid  property="grid2" title="缴费信息" autoFill="false"  width="773" height="400"  >
					<odin:gridJsonDataModel>
					  	<odin:gridDataCol name="aae002"/>
					  	<odin:gridDataCol name="aae003"/>	
					  	<odin:gridDataCol name="aae078"/>
					  	<odin:gridDataCol name="aae180"/>
					  	<odin:gridDataCol name="eac003"/>
					  	<odin:gridDataCol name="aae058"/>
					  	<odin:gridDataCol name="aae020"/>
					  	<odin:gridDataCol name="aae022"/>
					  	<odin:gridDataCol name="aae021"/>
					  	<odin:gridDataCol name="aae023"/>	
					  	<odin:gridDataCol name="aaa115"/>
					  	<odin:gridDataCol name="aae079s" isLast="true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>	
				    	<odin:gridRowNumColumn />
						<odin:gridColumn  header="应缴年月" dataIndex="aae003" edited="false" width="60"/>
						<odin:gridColumn  header="费款所属期" dataIndex="aae002" edited="false" width="90"/>
					  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="80" editor="select" codeType="aae078" edited="false"/>
				        <odin:gridColumn  header="人员缴费基数" dataIndex="aic020" edited="false" width="100"/>
				        <odin:gridColumn  header="缴费月数" dataIndex="eac003" width="60"/>
				        <odin:gridColumn  header="总金额" dataIndex="aae058" width="60"/>
					  	<odin:gridColumn  header="单位应缴金额" dataIndex="aae020" width="90"/>
					  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" width="90"/>
					  	<odin:gridColumn  header="单位应缴划账户金额" dataIndex="aae021" width="120"/> 	
					  	<odin:gridColumn  header="个人应缴划账金额" dataIndex="aae023" width="110"/>
					  	<odin:gridColumn  header="应缴类型" dataIndex="baa115" width="80" codeType="baa115" editor="select" edited="false"/>
					  	<odin:gridColumn  header="到账年月" dataIndex="aae079s" width="80" isLast="true"/>
					</odin:gridColumnModel>
					<odin:gridJsonData>{data:[]}
					</odin:gridJsonData>
				</odin:editgrid>	
			</td>
		</tr>
   	  </table>
   </odin:tabCont>	
</odin:tab>  
</odin:form> 
</odin:base>
</body>
</html>

