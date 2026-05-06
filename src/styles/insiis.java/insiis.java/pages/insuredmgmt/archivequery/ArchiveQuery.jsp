 <%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<%@page import="com.insigma.odin.framework.sys.SysfunctionManager"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="getAbnormalInsureStub.js"></script>
<script type="text/javascript" src="getIca5InfoStub.js"></script>
<script type="text/javascript" src="getAaa005Stub.js"></script>
<script type="text/javascript" src="getInsureCollectInfonosStub.js"></script>
<script type="text/javascript" src="getHangAccountInfoStub.js"></script>
<script type="text/javascript" src="getAc02Ac20InfoStub.js"></script>
<script type="text/javascript" src="archivequery.js"></script>
<script type="text/javascript" src="getPersonnelPropertyStub.js"></script>
<script type="text/javascript" src="getPersonnelBasicInfoStub.js"></script>
<script type="text/javascript" src="getPersonnelInsuranceInfoStub.js"></script>
<script type="text/javascript" src="getPersonArchiveQueryStub.js"></script>
<script type="text/javascript" src="getAae140KeyAndValueStub.js"></script>
<script type="text/javascript" src="getInsureCollectInfoStub.js"></script>
<script type="text/javascript" src="getOldAgeAccountInfoStub.js"></script>
<script type="text/javascript" src="getMedicalAccountInfoStub.js"></script>
<script type="text/javascript" src="getMedicalDeskAccountInfoStub.js"></script>
<script type="text/javascript" src="getMedicalBlackListStub.js"></script>
<script type="text/javascript" src="getMedicalYearParaStub.js"></script>
<script type="text/javascript" src="getPersonnelHistoryInsuranceInfoStub.js"></script>
<script type="text/javascript" src="getArchivePersonMedicalBaseStub.js"></script>
<script type="text/javascript" src="getPersonnelNaturalInsuranceInfoStub.js"></script>
<script type="text/javascript" src="getMedicalInsureKeyAndValueStub.js"></script>
<script type="text/javascript" src="getMedicalAccountByAccountStateStub.js"></script>
<script type="text/javascript" src="getReceiveCardInfoStub.js"></script>
<script type="text/javascript" src="getSpecialMedicalBlackListStub.js"></script>
<script type="text/javascript" src="getTelStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/applyespecially/queryItemStub.js"></script>
<script type="text/javascript" src="getAic004Stub.js"></script>
<script type="text/javascript" src="getAic005Stub.js"></script>
<script type="text/javascript" src="getaic020ybStub.js"></script>
<script type="text/javascript" src="getBZDxxStub.js"></script>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/Qmcb/cxlh/SaveAction.do?method=save"> 
<odin:hidden property="aac001_1" />
<odin:hidden property="describe"/>
<odin:hidden property="biaozhi"/>
<odin:hidden property="functionid" value="<%=SysfunctionManager.getModuleSysfunction().getFunctionid()%>"/>
<odin:hidden property="modName" value="<%=SysfunctionManager.getModuleSysfunction().getTitle()%>"/>
</odin:form>
<form name="clearForm">
<odin:tab id="tab" width="100%" height="750" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="操作日志" id="tab2"></odin:tabItem>
       <odin:tabItem title="参保信息" id="tab9"></odin:tabItem>
       <odin:tabItem title="缴费信息" id="tab3"></odin:tabItem>
       <odin:tabItem title="未产生应征数" id="tab10"></odin:tabItem>
       <odin:tabItem title="待遇享受信息" id="tab11"></odin:tabItem>
       <odin:tabItem title="养老账户" id="tab5" ></odin:tabItem>
       <odin:tabItem title="非正常户信息" id="tab6" ></odin:tabItem>
       <odin:tabItem title="财务支付信息" id="tab7" ></odin:tabItem>
       <odin:tabItem title="被征地信息" id="tab8" isLast="true"></odin:tabItem>
   </odin:tabModel>
     <!-- <odin:tabItem title="城保账户" id="tab6" ></odin:tabItem>
       <odin:tabItem title="农保账户" id="tab6_2" ></odin:tabItem>
       <odin:tabItem title="医保报销明细" id="tab7" ></odin:tabItem>
       <odin:tabItem title="农保年度参保信息" id="tab4"></odin:tabItem>
       <odin:tabItem title="医保黑名单" id="tab8" isLast="true"></odin:tabItem> -->
   
   <odin:tabCont itemIndex="tab1" className="tab1">
        <tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys" onPersonCleared=""/>
        <div id="basicinfo">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
					<odin:hidden property="aac001" />
					<odin:textEdit property="aae135" label="证件号码" maxlength="18" readonly="true"
						 />
					<odin:textEdit property="aac003" label="姓名" maxlength="50" readonly="true"
						 />
					<odin:select property="aaa029" label="证件类型"  readonly="true"
						 codeType="AAA029" />
				</tr>
				<tr>
					<odin:select property="aac004" label="性别"  readonly="true"
						codeType="AAC004" />
					<odin:dateEdit property="aac006_str" label="出生日期"  readonly="true"/>
					<odin:select property="aac005" label="民族"  readonly="true"
						 codeType="AAC005" />
				</tr>
				<tr>
					<odin:select property="aac009" label="户口性质" readonly="true"
						 codeType="AAC009" />
					<odin:textEdit property="aac010" label="户口所在地" maxlength="100" readonly="true"/>
					<odin:select property="aac011" label="文化程度" codeType="AAC011" readonly="true"/>
				</tr>
				<tr>
					<odin:dateEdit property="aac007_str" label="参加工作日期"  readonly="true"/>
						<odin:select property="aae147" label="本人定居生活地" codeType="AAE147" readonly="true"
						/>
					<odin:select property="aac012" label="个人身份"  readonly="true"
						 codeType="AAC012" />
				</tr>
				<tr>
				<odin:select property="aab301" label="所属行政区代码" codeType="AAB301" readonly="true"
						 />
					<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" readonly="true"/>
					<odin:select property="eab030" label="所属社区/村" codeType="EAB030" readonly="true"/>
				
				</tr>
				<tr>
					<odin:select property="aac014" label="专业技术职务" codeType="AAC014" readonly="true"/>
					<odin:select property="aac015" label="国家职业资格等级" codeType="AAC015" readonly="true"/>
					<odin:select property="aac020" label="行政职务(级别)" codeType="AAC020" readonly="true"/>
				</tr>
				<tr>
					<odin:select property="aac017" label="婚姻状况" codeType="AAC017" readonly="true"/>
					<odin:textEdit property="aab401" label="户籍证明编号" maxlength="20" readonly="true"/>
					<td colspan="2" align="center">
						<table>
							<tr>
								<odin:textEdit property="aae005_1" label="联系电话(固话)"
								               size="6" maxlength="4" value="0573" onchange="checkPhone_gu1()"/>
								<td nowrap>-</td>
								<odin:numberEdit property="aae005_2" maxlength="8" size="14"  onchange="checkPhone_gu2()"/>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
				<odin:select property="eac068" label="居保人员类别" codeType="EAC068" readonly="true"/>
					<odin:numberEdit property="eac101" label="手机" maxlength="11" readonly="true"/>
					<odin:textEdit property="aae007" label="邮政编码" maxlength="6" readonly="true"/>
				</tr>
				<tr>
					<odin:textEdit property="aae159" label="联系电子邮箱" readonly="true"/>
					<odin:textEdit property="aae006" label="地址" maxlength="100" size="" readonly="true"
						colspan="4" />
				</tr>
				<tr>
					<odin:select property="eac172" label="国籍/地区" codeType="EAC172" required="true" value="000"/>
					<odin:select property="eac173" label="就业证件类型" codeType="EAC173"  />
					<odin:dateEdit property="eac174" label="就业证件登记时间" format="Ymd"/>
				</tr>
				<tr>
				<odin:select property="eac165" label="临帐人员" required="true" editor="false" codeType="EAC165" value="0"/>
				<odin:textEdit property="mobile_no" label="市民卡绑定手机" />
				<odin:select property="akc058" label="人员异常标志" readonly="true" codeType="AKC058"/>
				</tr>
				<tr>
				<odin:textEdit property="aic020yb" label="职工医保申请基数"  readonly="true"/>
				<odin:select property="aic004" label="医保延缴标志" readonly="true" codeType="AIC004"/>
				<odin:textEdit property="aic005" label="医保延缴年月"  readonly="true"/>
				</tr>
				<tr>
					<odin:textarea property="aae013" label="备注" rows="4" colspan="8" readonly="true"/>
				</tr>
			</table>
		</div>
        <div id="specificinfo">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
					<odin:select property="eac145" label="双缴双保标识" codeType="EAC145"
						readonly="true"  />
					<odin:select property="eac125" label="农婚知青标识" codeType="EAC125"
						readonly="true"  />
					<odin:select property="eac146" label="协议参保标识" codeType="EAC146"
						readonly="true"  />
				</tr>
				<tr>
					<odin:select property="eac147" label="征地人员标识" codeType="EAC147"
						readonly="true"  />
					<odin:select property="aaa154" label="荣誉级别" codeType="AAA154"
						readonly="true"  />
					<odin:textEdit property="aac054_str" label="荣誉年月" 
						readonly="true"  />
				</tr>
				<tr>
					<odin:select property="eac148" label="居保标识" codeType="EAC148"
						readonly="true"  />
					<odin:select property="aac019" label="特殊工种" codeType="AAC019"
						readonly="true"  />
					<odin:textEdit property="eac065" label="特殊工种月数" maxlength="2"
						readonly="true"  />
				</tr>
				<tr>
						<odin:select property="akc021_str" label="医疗人员类别" codeType="AKC021"
						readonly="true" />
					<odin:select property="aaa152" label="军转级别" codeType="AAA152"
						readonly="true" />
					<odin:textEdit property="aac022" label="军龄" readonly="true"
						 />
				</tr>
				<tr>
					<odin:select property="eac144" label="减免人员标识" codeType="EAC144"
						readonly="true"  />
					<odin:select property="eac075" label="公务员标记" codeType="EAC075"
						readonly="true"  />
					<odin:select property="eac089" label="从业状态" codeType="EAC089"
						readonly="true" />
				</tr>
				<tr>

					<odin:select property="eac077" label="二乙" codeType="EAC077"
						readonly="true"  />
					<odin:select property="eac078" label="建国前老工人" codeType="EAC078"
						readonly="true" />
					<odin:select property="aac085" label="原工商业者" codeType="AAC085"
						readonly="true"  />
				</tr>	
				<tr>
					<odin:select property="eac200" label="二分二换标识" codeType="EAC200" readonly="true" />
					<odin:select property="eac122" label="延时退休标志" codeType="EAC122"  readonly="true" />
						  	   <odin:textEdit property="eac151" label="自谋职业临时征收号"  />
				</tr>	
				<tr>
					<odin:textEdit property="eac304" label="下乡年限(月)"  readonly="true" />
					<odin:textEdit property="eac311" label="下乡开始时间"  readonly="true" />
				</tr>	   			   			   		      		   
			</table>
		</div>
		
		
		<!-- <div id="choose">
	        <table align="center">
	           <tr>   
	              <td><input type="checkbox" name="currentInsure" checked='checked' onclick="changeCurrentInsure()"/><font size="2">当前参保缴费情况&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>    
	              <td><input type="checkbox" name="currentAndHistoryInsure" onclick="changeCurrentAndHistoryInsure()"/><font size="2">参保险种(含多次中断)信息&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>
	              <td><input type="checkbox" name="retireInsure" onclick="changeRetireInsure()"/><font size="2"/>退休险种情况&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>
	              <td><input type="checkbox" name="allInsure"  onclick="changeAllInsure()"/><font size="2">全部(包括终止)</font></td>
	           </tr>
	        </table>			
		</div> -->
		<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox1" title="人员基本信息" collapsible="true"></odin:groupBoxNew>
		<odin:groupBoxNew contentEl="specificinfo" property="mygroupBox2" title="人员特殊属性信息" collapsible="true"></odin:groupBoxNew>
		
		
		<!--		<odin:groupBoxNew contentEl="choose" property="mygroupBox3" title="险种查询选择信息" collapsible="true"></odin:groupBoxNew>
		  -->
		
        <table><tr><td><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab2" className="">
      <table><tr><td><div id="gridDiv_grid2"></div></td></tr></table>
   </odin:tabCont>
   
   <odin:tabCont itemIndex="tab9" className="">
			<table border="0" id="myformab02" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140ac02" label="险种"  size="10" codeType="AAE140"/> 
			     <td>
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="aae030beg" label="开始时间" format="Ym"  size="10"/>
			              <td>---</td>
			              <odin:dateEdit property="aae031end"   size="10" format="Ym"/>
			           </tr>
			        </table>
			     </td>
			     <odin:select property="aac008" label="参保状态" codeType="AAC008" size="10" /> 
			     <odin:select property="aac031" label="缴费状态"  codeType="AAC031" size="10" />
			     <td><odin:button text="查询"  handler="getAc02Ac20InfoChange"/></td>              
			   </tr> 	  		   
			</table>
			<table>
				<tr>
					<td>
					<div id="gridDiv_grid9"></div>
					</td>
				</tr>
				<!-- <tr>
					<td>
					<div id="gridDiv_grid9_2"></div>
					</td>
				</tr> -->
				
			</table>
		</odin:tabCont>
    
   <odin:tabCont itemIndex="tab3" className="">
		<odin:groupBox title="查询信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140s" label="险种" codeType="AAE140" size="11"/> 
			     <td>
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="aae003beg" label="应缴年月" format="Ym"  size="9"/>
			              <td>----</td>
			              <odin:dateEdit property="aae003end" size="9" format="Ym"/>
			              <odin:hidden property="aac001" />
			           </tr>
			        </table>
			     </td>
			     <odin:select property="aae017" editor="true" codeType="AAE017" label="核销标志" value="0" editor="false" size="9"></odin:select> 
			     <odin:select property="aae078" editor="true" codeType="AAE078" label="到帐标志" size="9"></odin:select> 
			     <td><odin:button text="查询(alt+Q)"  handler="getInsureCollectInfos"/></td>              
			   </tr> 	  		   
			</table>
			<odin:hidden property="bzdzh" value="0"/>
		</odin:groupBox> 
		<odin:groupBox title="信息">
		<tr>
			<table>
			<tr>
			<odin:textEdit property="gryjje" label="个人应缴金额" readonly="true" size="10"></odin:textEdit>
			<odin:textEdit property="grhzje" label="个人划账金额" readonly="true" size="10"></odin:textEdit>
			<odin:textEdit property="dwyjje" label="单位应缴金额" readonly="true" size="10"></odin:textEdit>
			<odin:textEdit property="dwhzje" label="单位划账金额" readonly="true" size="10"></odin:textEdit>
			</tr>
			</table>
		</tr>
		
		</odin:groupBox>         
      <table><tr><td><div id="gridDiv_grid3"></div></td></tr></table>
   </odin:tabCont>
   
      <odin:tabCont itemIndex="tab10" className="">
		<odin:groupBox title="查询信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140ss" label="险种" codeType="AAE140" size="20"/> 
			     <td>
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="aae003beg_1" label="应缴年月" format="Ym"  size="15"/>
			              <td>----</td>
			              <odin:dateEdit property="aae003end_1" size="15" format="Ym"/>
			              <odin:hidden property="aac001" />
			           </tr>
			        </table>
			     </td>
			     <td><odin:button text="查询(alt+Q)"  handler="getInsureCollectInfosno"/></td>              
			   </tr> 	  		   
			</table>
		</odin:groupBox>  
      <table><tr><td><div id="gridDiv_grid20"></div></td></tr></table>
   </odin:tabCont>
   <odin:tabCont itemIndex="tab5" className="">
   	<odin:groupBox title="查询信息">
			<table border="0" id="myform2" align="left" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aaa" label="险种" codeType="AAE140" size="80" filter="(aaa102 in('10','11','12','13','14','15','16'))"    />             
			   		<td><odin:button text="查询(alt+Q)"  handler="getOldAgeInsureInfos"/></td>              
			   	
			   </tr> 	  		   
			</table>
		</odin:groupBox> 
      <table><tr><td><div id="gridDiv_grid5"></div></td></tr></table>
      <table><tr><td><div id="gridDiv_grid5_2"></div></td></tr></table>
   </odin:tabCont>   
   <odin:tabCont itemIndex="tab6" className="">
   	<table><tr><td><div id="gridDiv_grid6"></div></td></tr></table>
   </odin:tabCont>
    <odin:tabCont itemIndex="tab7" className="">
   	<table><tr><td><div id="gridDiv_grid7"></div></td></tr></table>
   </odin:tabCont>
   <odin:tabCont itemIndex="tab8" className="">
   	<table>
   		<odin:tabLayOut></odin:tabLayOut>
   		<tr>
   		<odin:textEdit property="bab107" label="所属被征地项目" required="true"></odin:textEdit>
   		<odin:dateEdit property="bab110" label="征地时间" format="Ymd" required="true"></odin:dateEdit>
   		</tr>
   		<tr>
   		<odin:textEdit property="bac148" label="征地时年龄" required="true"></odin:textEdit>
   		<odin:dateEdit property="aac049" label="首次参保年月"></odin:dateEdit>
   		</tr>
   		<tr>
   		<odin:textEdit property="aab301_bzd" label="所属行政区" />
   		<odin:textEdit property="aaf013" label="乡镇街道" ></odin:textEdit>
<!--   		<odin:select property="aaf013" label="乡镇街道" codeType="AAF013"></odin:select>-->
   		</tr>
   		<tr>
<!--   		<odin:select property="aaf030" label="村社区" codeType="AAF030"></odin:select>-->
		<odin:textEdit property="aaf030" label="村社区" ></odin:textEdit>
   		<odin:dateEdit property="bae332" label="折算/补缴较晚年月"></odin:dateEdit>
   		</tr>
   		<tr>
   		<odin:select property="bae333" label="2019年12月31日前是否领取被征地生活保障"
   			data="['0','否'],['1','是']"></odin:select>
   		<odin:select property="bac150" label="被征地划分类型" data="['A','A类'],['B','B类'],['C','C类'],['D','D类'],['E','E类'],['F','F类'],['G','G类'],['H','H类']"></odin:select>
   		</tr>
   		<tr>
   		<odin:textarea property="aae013_bzd" label="备注" rows="4" colspan="8" />
   		</tr>
   	</table>
   	<odin:window id="window" width="500" height="450" title="药品明细" src="/pages/insuredmgmt/archivequery/ArchiveQuery_daiyumx.jsp"></odin:window>
   	<table><tr><td><div id="gridDiv_grid8"></div></td></tr></table>
   	<table><tr><td><div id="gridDiv_grid8_1"></div></td></tr></table>
   	<table><tr><td><div id="gridDiv_grid8_2"></div></td></tr></table>
   </odin:tabCont>
   
   <!-- 
   	 <odin:tabCont itemIndex="tab6" className="">
	<odin:groupBox title="账户信息(选择险种编码查看人员城保不同险种的账户信息)">
			<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140city" label="险种编码" required="true" codeType="AAE140" filter="aaa102 in ('20','22','23')" size="10" onchange="getCityMedicalInsure"/>   
			     <odin:textEdit property="akc087" label="历年账户结余金额"  readonly="true" size="13"/> 
			     <odin:textEdit property="ekc001" label="当前账户结余金额"  readonly="true" size="13"/>  
			     <odin:textEdit property="medicalMoney" label="账户总金额"  readonly="true" size="13"/>          
			   </tr> 
			   <tr>		        
			     <odin:select property="aae100" label="有效标志"  codeType="AAE100"  readonly="true" size="10"/>   
			     <odin:select property="eac054" label="医保卡状态"  codeType="EAC054"  readonly="true" size="10"/> 
			     <odin:select property="akc021" label="医疗人员类别"  codeType="AKC021"  readonly="true" size="10"/>  
			     <odin:textEdit property="eac005" label="累计计息积数"  readonly="true" size="13"/>        
			   </tr> 	   	  		   
			</table>
			<table>
			   <tr>
			     <td width="19%" align="center"><font size="2">社保卡状态：<label id="societystate" ></label></font></td>
			     <td width="19%" align="center"><font size="2">社保卡号：<label id="societycard" ></label></font></td>
			     <td width="19%" align="center"><font size="2">领卡人：<label id="receiveperson" ></label></font></td>	
			     <td width="19%" align="center"><font size="2">领卡时间：<label id="receivetime" ></label></font></td>				     		   
			     <td width="24%" align="right">
			       <font size="2" color="red">&nbsp;&nbsp;&nbsp;城保总账户金额:</font><label id="citymoney" ></label>
			     </td>
			   </tr>
			</table>
	  </odin:groupBox> 
      <iframe frameborder='0' id="iframe" width='100%' height='450'></iframe>
   </odin:tabCont>
   <odin:tabCont itemIndex="tab6_2" className="">
	<odin:groupBox title="账户信息(选择险种编码查看人员农保不同险种的账户信息)">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140country" label="险种编码" required="true" codeType="AAE140" filter="aaa102 in ('25','26')" size="10" onchange="getCountryMedicalInsure"/>   
			     <odin:textEdit property="akc087country" label="历年账户结余金额"  readonly="true" size="13"/> 
			     <odin:textEdit property="ekc001country" label="当前账户结余金额"  readonly="true" size="13"/>  
			     <odin:textEdit property="medicalMoneycountry" label="账户总金额"  readonly="true" size="13"/>          
			   </tr> 
			   <tr>		        
			     <odin:select property="aae100country" label="有效标志"  codeType="AAE100" readonly="true" size="10"/>   
			     <odin:select property="eac054country" label="医保卡状态"  codeType="EAC054"  readonly="true" size="10"/> 
			     <odin:select property="akc021country" label="医疗人员类别"  codeType="AKC021"  readonly="true" size="10"/>  
			     <odin:textEdit property="eac005country" label="累计计息积数"  readonly="true" size="13"/>        
			   </tr> 	   	  		   
			</table>
			<table>
			   <tr>
			     <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			     &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
			     <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			     &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
			     <td align="right">
			       <font size="2" color="red">&nbsp;&nbsp;农保总账户金额:</font><label id="countrymoney" ></label>
			     </td>
			   </tr>
			</table>			
	  </odin:groupBox> 
      <iframe frameborder='0' id="iframe2" width='100%' height='450'></iframe>
   </odin:tabCont>   
   <odin:tabCont itemIndex="tab7" className="">
	    <odin:groupBox title="查询条件">
			<table border="0" id="myform1" align="center" width="98%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:textEdit property="eke054" label="年度" maxlength="4" size="16"/> 
			     <td>
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="ake010beg" label="结算时间"  size="10"/>
			              <td>----</td>
			              <odin:dateEdit property="ake010end" size="10" />
			           </tr>
			        </table>
			     </td>
			     <odin:select property="aka078" editor="true" codeType="AKA078" label="报销方式"  size="13"></odin:select>   	                 
			   </tr> 
			   <tr> 
			      <odin:select property="aka030" label="结算类型" codeType="AKA030" size="13"/> 
			      <td>
			        <table align="center">
			           <tr>
			              <td><input type="checkbox" name="allAccount" checked='checked'  onclick="changeCheckBox1()"/><font size="2">全部</font></td>
			              <td><input type="checkbox" name="ctiyAccount" onclick="changeCheckBox2()"/><font size="2" >城保</font></td>
			              <td><input type="checkbox" name="countryAccount" onclick="changeCheckBox3()"/><font size="2">农保</font></td>
			           </tr>
			        </table>			      
			      </td>
			      <td align="right"><odin:button text="查询(alt+Q)"  handler="getMedicalAccountInfoByCondition"/></td>  
			   </tr>	  		   
			</table>
	    </odin:groupBox>    
        <table><tr><td><div id="gridDiv_grid7"></div></td></tr></table>
   </odin:tabCont> 
   <odin:tabCont itemIndex="tab4" className="">
        <table><tr><td><div id="gridDiv_grid10"></div></td></tr></table>
        <table><tr><td><div id="gridDiv_grid11"></div></td></tr></table>
   </odin:tabCont>           
   <odin:tabCont itemIndex="tab8" className="">
        <table><tr><td><div id="gridDiv_grid8"></div></td></tr></table>
        <table><tr><td><div id="gridDiv_grid13"></div></td></tr></table>
   </odin:tabCont>  
    -->  
 
</odin:tab>	

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae017" codeType="AAE017" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac050" codeType="AAC050" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae160" codeType="AAE160" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa119" codeType="AAA119" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac040" codeType="EAC040" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac002" codeType="EAC002" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz025" codeType="EAZ025" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz026" codeType="EAZ026" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae016" codeType="AAE016" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka030" codeType="AKA030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa115" codeType="AAA115" ></odin:gridSelectColJs>


<!-- <odin:editgrid property="grid1" applyTo="gridDiv_grid1"  width="784" height="184"   autoFill="false">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="aaz159"/>
	  <odin:gridDataCol name="aae140"/>
	  <odin:gridDataCol name="eac070"/>
	    <odin:gridDataCol name="ezd001"/>
	  <odin:gridDataCol name="aac008"/> 
	  <odin:gridDataCol name="aac031"/>	  
	  <odin:gridDataCol name="aac033" /> 
	  <odin:gridDataCol name="aae030" />  
	  <odin:gridDataCol name="aae041" /> 
	  <odin:gridDataCol name="aae042" />
	  <odin:gridDataCol name="aae031" />  
	  <odin:gridDataCol name="aae036" />
	  <odin:gridDataCol name="aic020"/>
	  <odin:gridDataCol name="aaz289"/> 
	  <odin:gridDataCol name="aab033"/>
	  <odin:gridDataCol name="aic001"/>
	  <odin:gridDataCol name="aae003"/>
	  <odin:gridDataCol name="aac013"/>
	  <odin:gridDataCol name="eac066"/>
	  <odin:gridDataCol name="aab004" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
      <odin:gridColumn  header="参保关系ID" width="80" dataIndex="aaz159" edited="false"/>
	  <odin:gridColumn  id="yes" header="险种" width="60" codeType="AAE140" editor="select" edited="false" dataIndex="aae140" />
	  <odin:gridColumn  header="特殊标志" width="80" dataIndex="ezd001" codeType="EZD001" editor="select"/>
	  <odin:gridColumn  header="待遇享受状态" width="80" dataIndex="eac070" codeType="EAC070" editor="select" edited="false"/>
	  <odin:gridColumn  header="人员参保状态" width="80" dataIndex="aac008" codeType="AAC008" editor="select" edited="false"/>
	  <odin:gridColumn  header="缴费状态" width="62" dataIndex="aac031" codeType="AAC031" editor="select" edited="false"/>
	  <odin:gridColumn  header="首次参保时间" width="80" dataIndex="aac033"  edited="false"/>
	  <odin:gridColumn  header="本次参保时间"  width="80" dataIndex="aae030"  edited="false"/>
	  <odin:gridColumn  header="参保开始年月"  width="80" dataIndex="aae041" edited="false"/>
	  <odin:gridColumn  header="参保终止年月"  width="80" dataIndex="aae042" edited="false"/>
	  <odin:gridColumn  header="缴费终止日期"  width="80" dataIndex="aae031" edited="false"/>
	  <odin:gridColumn  header="经办日期"  width="120" dataIndex="aae036" edited="false"/>
	  <odin:gridColumn  header="缴费基数" width="60" dataIndex="aic020" edited="false"/>
	  <odin:gridColumn  header="缴费比例" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
	  <odin:gridColumn  header="征收方式" width="120" dataIndex="aab033" codeType="AAB033" editor="select" edited="false"/>
	  <odin:gridColumn  header="视同缴费月数" width="80" dataIndex="aic001" />
	  <odin:gridColumn  header="最近缴费年月" width="80" dataIndex="aae003" />
	  <odin:gridColumn  header="用工形式" width="80" dataIndex="aac013" codeType="AAC013" editor="select"/>
	  <odin:gridColumn  header="参保身份" width="80" dataIndex="eac066" codeType="EAC066" editor="select"/>
	  <odin:gridColumn  header="参保单位" width="200" dataIndex="aab004"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
 -->

<odin:editgrid property="grid2" applyTo="gridDiv_grid2"  width="786" height="556" autoFill="false"  rowDbClick="getChangeInfo">
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aae002"/>
	  <odin:gridDataCol name="aae284"/> 
	  <odin:gridDataCol name="aae217"/>
	  <odin:gridDataCol name="aae218"/> 
	  <odin:gridDataCol name="aaa121"/> 
	  <odin:gridDataCol name="change"/>
	  <odin:gridDataCol name="changeFlag"/>
	  <odin:gridDataCol name="archiveFlag"/>
	  <odin:gridDataCol name="aae011"/> 
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="aaz002"/>     
	  <odin:gridDataCol name="aae014" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
	  <odin:gridColumn  id="yes" header="业务年月" width="80" edited="false" dataIndex="aae002" />
	  <odin:gridColumn  header="业务所属时间" hidden="true" width="80" dataIndex="aae284" edited="false"/>
	  <odin:gridColumn  header="开始时间" width="130" dataIndex="aae217"  edited="false"/>
	  <odin:gridColumn  header="审核时间" width="130" dataIndex="aae218"  edited="false"/>
	  <odin:gridColumn  header="业务类型" width="150" dataIndex="aaa121" codeType="AAA121"  editor="select" edited="false"  edited="false"/>
	  <odin:gridColumn  header="变动信息" width="100" dataIndex="change" renderer="changeToUrl" />
	  <odin:gridColumn  header="参保信息变动标志" hidden="true" width="20"  dataIndex="changeFlag" />
	  <odin:gridColumn  header="基本信息变动标志" hidden="true" width="20"  dataIndex="archiveFlag" />
	  <odin:gridColumn  header="属性变动标志" hidden="true" width="20"  dataIndex="propertyFlag" />
	  <odin:gridColumn  header="经办人" width="90" dataIndex="aae011" edited="false"/>
	  <odin:gridColumn  header="操作日志ID" width="100" hidden="true"  dataIndex="opseno" edited="false"/>
	  <odin:gridColumn  header="业务ID" width="100" hidden="true"   dataIndex="aaz002"  edited="false"/>
	  <odin:gridColumn  header="审核人" width="90" dataIndex="aae014"  edited="false" isLast="true"/>
	  
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>  
  <odin:separator />
  <odin:buttonForToolBar text="导出EXCEL" handler="expExcelData"></odin:buttonForToolBar>
  <odin:buttonForToolBar text="打印应征信息" handler="billPrintData" isLast="true"></odin:buttonForToolBar>   
</odin:toolBar>
<odin:editgrid  property="grid3" topBarId="myToolBar" applyTo="gridDiv_grid3" counting="true" grouping="true" groupCol="year"  autoFill="false"  width="783" height="436" >
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="year"/>	
	  	<odin:gridDataCol name="aae140"/>
	  	<odin:gridDataCol name="ezd001"/>
	  	<odin:gridDataCol name="aaz223"/>
	  	<odin:gridDataCol name="aae002"/>
	  	<odin:gridDataCol name="aae003"/>
	    <odin:gridDataCol name="aaa115"/>
	  	<odin:gridDataCol name="eac002"/>	    	
	  	<odin:gridDataCol name="aae078"/>
	  	<odin:gridDataCol name="aae017"/>
	  	<odin:gridDataCol name="aic020"/>
	  	<odin:gridDataCol name="eac003"/>
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae020"/>
	  	<odin:gridDataCol name="aae022"/>
	  	<odin:gridDataCol name="aae021"/>
	  	<odin:gridDataCol name="aae023"/>	
	  	<odin:gridDataCol name="aae024"/>
	  	<odin:gridDataCol name="aae025"/>
	  	<odin:gridDataCol name="grje" type="float"/>
	  	<odin:gridDataCol name="bzdje" type="float"/>
	  	<odin:gridDataCol name="aae026"/>
	  	<odin:gridDataCol name="aae027"/>
	  	<odin:gridDataCol name="aae028"/>
	    <odin:gridDataCol name="aaz289"/>
	    <odin:gridDataCol name="aaa121"/>
	  	<odin:gridDataCol name="aae029"/>
	  	<odin:gridDataCol name="aab001" type="string"/>
        <odin:gridDataCol name="aab004"/>  
	  	<odin:gridDataCol name="aae079" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="年度" dataIndex="year" width="60" hidden="true"/>
		<odin:gridColumn id="yes" header="应缴id" dataIndex="aaz223" width="60" hidden="true"/>
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="60"/>
		<odin:gridColumn  header="单位编码" dataIndex="aab001" width="60" edited="false" renderer="changeToUrl3"/>	  	
        <odin:gridColumn  header="单位名称" dataIndex="aab004" width="120" edited="false"/>
		<odin:gridColumn  header="特殊属性" dataIndex="ezd001" editor="select" codeType="EZD001" edited="false" width="60"/>
		<odin:gridColumn  header="应缴年月" dataIndex="aae003" width="60"/>
		<odin:gridColumn  header="业务期" dataIndex="aae002" edited="false" width="50"/>
		<odin:gridColumn  header="人员缴费基数" dataIndex="aic020" countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
        <odin:gridColumn  header="缴费月数" dataIndex="eac003" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
	  	<odin:gridColumn  header="应缴类型" dataIndex="aaa115" width="60" codeType="AAA115" editor="select" edited="false"/>
	  	<odin:gridColumn  header="人员应征明细类型" dataIndex="eac002" width="50" codeType="EAC002" editor="select" edited="false" width="80"/>		
	  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="60" editor="select" codeType="AAE078" edited="false"/>
	  	<odin:gridColumn  header="到账日期" dataIndex="aae079" width="80" />
	  	<odin:gridColumn  header="核销标志" dataIndex="aae017" width="80" editor="select" codeType="AAE017" edited="false" hidden="true"/>
        <odin:gridColumn  header="应缴总金额" dataIndex="aae058" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
        <odin:gridColumn  header="个人账户总金额(3%补贴)" dataIndex="grje" countType="sum" summaryRenderer="odin.defaultSumRender" width="90"/>
        <odin:gridColumn  header="被征地专户金额" dataIndex="bzdje" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
	  	<odin:gridColumn  header="单位应缴金额(5%补贴)" dataIndex="aae020" countType="sum"  summaryRenderer="odin.defaultSumRender" width="90"/>
	  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" countType="sum" summaryRenderer="odin.defaultSumRender" width="90"/>
	  	<odin:gridColumn  header="单位应缴划账金额(缴费年限补贴)" dataIndex="aae021" countType="sum" summaryRenderer="odin.defaultSumRender" width="120"/> 	
	  	<odin:gridColumn  header="个人应缴划账金额(缴费补贴)" dataIndex="aae023" countType="sum" summaryRenderer="odin.defaultSumRender" width="110"/>
	  	<odin:gridColumn  header="财政应拨款金额" dataIndex="aae024" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/> 	
	  	<odin:gridColumn  header="财政应拨款划账户金额" dataIndex="aae025" countType="sum" summaryRenderer="odin.defaultSumRender" width="140"/>
	  	<odin:gridColumn  header="个人账户应缴统筹金额" dataIndex="aae026" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/> 	
	    <odin:gridColumn  header="缴费档次" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
	      <odin:gridColumn  header="业务类型" width="100" dataIndex="aaa121" codeType="AAA121" editor="select" edited="false"/>
	  	<odin:gridColumn  header="个人账户应缴筹划账金额" dataIndex="aae027" hidden="true" countType="sum" summaryRenderer="odin.defaultSumRender" width="140" isLast="true"/>
	
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>


<odin:toolBar property="myToolBar1">
  <odin:separator />
  <odin:fill></odin:fill>  
  <odin:separator />
  <odin:buttonForToolBar text="导出EXCEL" handler="expExcelData"></odin:buttonForToolBar>
  <odin:buttonForToolBar text="打印应征信息" handler="billPrintData" isLast="true"></odin:buttonForToolBar>   
</odin:toolBar>
<odin:editgrid  property="grid20" topBarId="myToolBar1" applyTo="gridDiv_grid20" counting="true" grouping="true" groupCol="year"  autoFill="false"  width="783" height="436" >
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="year"/>	
	  	<odin:gridDataCol name="aae140"/>
	  	<odin:gridDataCol name="ezd001"/>
	  	<odin:gridDataCol name="aaz223"/>
	  	<odin:gridDataCol name="aae002"/>
	  	<odin:gridDataCol name="aae003"/>
	    <odin:gridDataCol name="aaa115"/>
	  	<odin:gridDataCol name="eac002"/>	    	
	  	<odin:gridDataCol name="aae078"/>
	  	<odin:gridDataCol name="aae017"/>
	  	<odin:gridDataCol name="aic020"/>
	  	<odin:gridDataCol name="eac003"/>
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae020"/>
	  	<odin:gridDataCol name="aae022"/>
	  	<odin:gridDataCol name="aae021"/>
	  	<odin:gridDataCol name="aae023"/>	
	  	<odin:gridDataCol name="aae024"/>
	  	<odin:gridDataCol name="aae025"/>
	  	<odin:gridDataCol name="aae026"/>
	  	<odin:gridDataCol name="aae027"/>
	  	<odin:gridDataCol name="aae028"/>
	  	<odin:gridDataCol name="aae029"/>
	  	<odin:gridDataCol name="aab001" type="string"/>
        <odin:gridDataCol name="aab004"/>  
	  	<odin:gridDataCol name="aae079" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="年度" dataIndex="year" width="60" hidden="true"/>
		<odin:gridColumn id="yes" header="应缴id" dataIndex="aaz223" width="60" hidden="true"/>
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="300"/>
		<odin:gridColumn  header="特殊属性" dataIndex="ezd001" editor="select" codeType="EZD001" hidden="true" edited="false" width="70"/>
		<odin:gridColumn  header="应缴年月" dataIndex="aae003" width="250" />
		<odin:gridColumn  header="业务期" dataIndex="aae002" edited="false" hidden="true" width="90"/>
	  	<odin:gridColumn  header="应缴类型" dataIndex="aaa115" width="80" codeType="AAA115" hidden="true" editor="select" edited="false"/>
	  	<odin:gridColumn  header="人员应征明细类型" dataIndex="eac002" width="50" codeType="EAC002" hidden="true" editor="select" edited="false"/>		
	  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="80" editor="select" codeType="AAE078" hidden="true" edited="false"/>
	  	<odin:gridColumn  header="核销标志" dataIndex="aae017" width="80" editor="select" codeType="AAE017" hidden="true" edited="false"/>
        <odin:gridColumn  header="人员缴费基数" dataIndex="aic020" countType="sum" summaryRenderer="odin.defaultSumRender" hidden="true" width="100"/>
        <odin:gridColumn  header="缴费月数" dataIndex="eac003" countType="sum" summaryRenderer="odin.defaultSumRender" hidden="true" width="60"/>
        <odin:gridColumn  header="总金额" dataIndex="aae058" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" hidden="true"/>
	  	<odin:gridColumn  header="单位应缴金额" dataIndex="aae020" countType="sum"  summaryRenderer="odin.defaultSumRender" width="90" hidden="true"/>
	  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" countType="sum" summaryRenderer="odin.defaultSumRender" hidden="true" width="90"/>
	  	<odin:gridColumn  header="单位应缴划账户金额" dataIndex="aae021" countType="sum" summaryRenderer="odin.defaultSumRender" width="120" hidden="true"/> 	
	  	<odin:gridColumn  header="个人应缴划账金额" dataIndex="aae023" countType="sum" summaryRenderer="odin.defaultSumRender" width="110" hidden="true"/>
	  	<odin:gridColumn  header="财政应拨款金额" dataIndex="aae024" countType="sum" summaryRenderer="odin.defaultSumRender" width="100" hidden="true"/> 	
	  	<odin:gridColumn  header="财政应拨款划账户金额" dataIndex="aae025" countType="sum" summaryRenderer="odin.defaultSumRender" width="140" hidden="true"/>
	  	<odin:gridColumn  header="个人账户应缴统筹金额" dataIndex="aae026" countType="sum" summaryRenderer="odin.defaultSumRender" width="100" hidden="true"/> 	
	  	<odin:gridColumn  header="个人账户应缴筹划账金额" dataIndex="aae027" hidden="true" countType="sum" summaryRenderer="odin.defaultSumRender"  width="140"/>
	  	<odin:gridColumn  header="单位编码" dataIndex="aab001" width="80" edited="false" renderer="changeToUrl3" hidden="true"/>	  	
        <odin:gridColumn  header="单位名称" dataIndex="aab004" width="120" edited="false" hidden="true"/>
	  	<odin:gridColumn  header="到账日期" dataIndex="aae079" width="80" isLast="true" hidden="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>


<odin:toolBar property="myToolBar1">
	  <odin:separator />
	  <odin:fill></odin:fill>  
	  <odin:separator />
	   <odin:buttonForToolBar text="打印养老账户" handler="billPrintData" isLast="true"></odin:buttonForToolBar> 
	  </odin:toolBar>
<odin:gridWithPagingTool property="grid4" applyTo="gridDiv_grid5" topToolBar="myToolBar1" title="养老保险在职职工个人年度帐户" counting="true" grouping="true" groupCol="aae001" autoFill="false"  width="786" height="330">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaa119" />
  <odin:gridDataCol name="aae001" />   
  <odin:gridDataCol name="lastYearMoney"/>
  <odin:gridDataCol name="lastYearPersonMoney"/>  
  <odin:gridDataCol name="lastYearAccrual"/>  
  <odin:gridDataCol name="lastYearPersonAccrual"/>
  <odin:gridDataCol name="payBase"/>
  <odin:gridDataCol name="payMonths"/>
  <odin:gridDataCol name="thisYearMoney"/>
  <odin:gridDataCol name="thisYearPersonMoney"/>
  <odin:gridDataCol name="thisYearAccrual"/>  
  <odin:gridDataCol name="thisYearPersonAccrual"/>  
  <odin:gridDataCol name="laterYearMoney"/>
  <odin:gridDataCol name="laterYearPersonMoney" />   
  <odin:gridDataCol name="eia001"/> 
  <odin:gridDataCol name="eac038" />  
  <odin:gridDataCol name="eic209" />  
    <odin:gridDataCol name="eac058" />  
  <odin:gridDataCol name="eic208" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="账户类型" width="110" codeType="AAA119" editor="select" edited="false" dataIndex="aaa119" />
  <odin:gridColumn  header="年度" width="60" dataIndex="aae001" />
  <odin:gridColumn  header="上年末累计储存额" countType="sum" summaryRenderer="odin.defaultSumRender" width="120" dataIndex="lastYearMoney" />
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonMoney" />
  <odin:gridColumn  header="上年末累计储存额利息" countType="sum" summaryRenderer="odin.defaultSumRender" width="150" dataIndex="lastYearAccrual" />
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonAccrual" />
  <odin:gridColumn  header="本年缴费基数" countType="sum" summaryRenderer="odin.defaultSumRender" width="100" dataIndex="payBase" />
  <odin:gridColumn  header="本年缴费月数" countType="sum" summaryRenderer="odin.defaultSumRender" width="100" dataIndex="payMonths" />
  <odin:gridColumn  header="本年末累计缴费月数" width="100" dataIndex="eac058" />
  <odin:gridColumn  header="本年本金" countType="sum" summaryRenderer="odin.defaultSumRender"  width="80" dataIndex="thisYearMoney"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonMoney"/>
  <odin:gridColumn  header="本年利息" countType="sum" summaryRenderer="odin.defaultSumRender" width="80" dataIndex="thisYearAccrual"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonAccrual"/> 
  <odin:gridColumn  header="年末累计储存额" countType="sum" summaryRenderer="odin.defaultSumRender" width="120" dataIndex="laterYearMoney"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="laterYearPersonMoney"/>
  <odin:gridColumn  header="记账利率" width="80" dataIndex="eia001"/> 
  <odin:gridColumn  header="结息截至年月" width="90" dataIndex="eac038"/>
  <odin:gridColumn  header="缴费备注" width="220" dataIndex="eic209"/>
  <odin:gridColumn  header="基数备注" width="220" dataIndex="eic208" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>



<odin:editgrid property="grid5" applyTo="gridDiv_grid5_2" title="98年前缴费信息表" counting="true"  grouping="true" groupCol="aae140" autoFill="false" width="786" height="200">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aae001" />
  <odin:gridDataCol name="aab001" />
    <odin:gridDataCol name="aab004" />
  <odin:gridDataCol name="aae140" />
  <odin:gridDataCol name="aic079" />
  <odin:gridDataCol name="aic020" />
  <odin:gridDataCol name="aic080" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="年度" width="100" dataIndex="aae001" />
  <odin:gridColumn  header="单位编码" width="100" dataIndex="aab001" />
   <odin:gridColumn  header="单位名称" width="100" dataIndex="aab004" />
  <odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="250"/>
  <odin:gridColumn  header="年度工资总额" width="80" dataIndex="aic080"/>
  <odin:gridColumn  header="缴费月数" countType="sum" summaryRenderer="odin.defaultSumRender" width="80" dataIndex="aic079" />
  <odin:gridColumn  header="月缴费基数" width="100" dataIndex="aic020" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>




<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae017" codeType="AAE017" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac050" codeType="AAC050" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae160" codeType="AAE160" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa119" codeType="AAA119" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac040" codeType="EAC040" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac002" codeType="EAC002" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz025" codeType="EAZ025" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz026" codeType="EAZ026" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae016" codeType="AAE016" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa121_ac02" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa121_ac20" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka030" codeType="AKA030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa115" codeType="AAA115" ></odin:gridSelectColJs>

	<odin:editgrid property="grid99" applyTo="gridDiv_grid9" title="人员当前参保信息" pageSize="20"  url="/common/pageQueryAction.do?method=query" isFirstLoadData="true" forceNoScroll="false"
		width="782" height="220" autoFill="false" >

		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aab001" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="eac070" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aac008" />
			<odin:gridDataCol name="aac031" />
			<odin:gridDataCol name="aac033" />
			<odin:gridDataCol name="aab050" />
			<odin:gridDataCol name="aae041" />
			<odin:gridDataCol name="aae042" />
			<odin:gridDataCol name="aaa121_ac20" />
			<odin:gridDataCol name="aaa121_ac02" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="aaz289" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aic079" />
			<odin:gridDataCol name="aic001" />
			<odin:gridDataCol name="aac013" />
			<odin:gridDataCol name="eac066" />
			<odin:gridDataCol name="aab004" />
			<odin:gridDataCol name="ryzt" />
			<odin:gridDataCol name="tong" />
			<odin:gridDataCol name="opseno_ac02" />
			<odin:gridDataCol name="opseno_ac20" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
	  <odin:gridColumn  id="yes" header="险种" width="80" codeType="AAE140" editor="select" edited="false" dataIndex="aae140" />
	   <odin:gridColumn  header="首次参保时间" width="80" dataIndex="aac033"  edited="true"/>
	  <odin:gridColumn  header="参保单位" width="150" dataIndex="aab004" />
	  <odin:gridColumn   header="组织编码" width="70" dataIndex="aab001" edited="false" hidden="false"/>
	  <odin:gridColumn  header="参保变动期"  width="80" dataIndex="aae041" edited="false" hidden="false"/>
	  <odin:gridColumn  header="缴费基数" width="60" dataIndex="aic020" edited="false"/>
	  <odin:gridColumn  header="特殊标志" width="80" dataIndex="ezd001" codeType="EZD001" editor="select" edited="false"/>
	  <odin:gridColumn  header="缴费比例" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
	  <odin:gridColumn  header="待遇享受状态" width="80" dataIndex="eac070" codeType="EAC070" editor="select" edited="false"/>
	  <odin:gridColumn  header="参保状态" width="80" dataIndex="aac008" codeType="AAC008" editor="select" edited="false"/>
	  <odin:gridColumn  header="缴费状态" width="62" dataIndex="aac031" codeType="AAC031" editor="select" edited="false"/>
	   <odin:gridColumn  header="人员状态" width="100" dataIndex="ryzt" edited="false"/>
	  <odin:gridColumn  header="参保日期"  width="80" dataIndex="aab050" edited="false" hidden="false"/>
	  <odin:gridColumn  header="缴费变动期"  width="80" dataIndex="aae042" edited="false" hidden="false"/>
	  <odin:gridColumn  header="视同缴费月数" width="80" dataIndex="aic001" />
	   <odin:gridColumn  header="实际缴费月数" width="80" dataIndex="aic079" />
	   <odin:gridColumn  header="统帐前缴费月数" width="80" dataIndex="tong" />
      <odin:gridColumn   header="组织ID" width="70" dataIndex="aaz001" edited="false" hidden="true"/>
	  <odin:gridColumn   header="人员ID" width="70" dataIndex="aac001" edited="true" hidden="true"/>
	  <odin:gridColumn  header="征收方式" width="120" dataIndex="aab033" codeType="AAB033" editor="select" edited="false" hidden="true"/>
	  <odin:gridColumn  header="用工形式" width="80" dataIndex="aac013" codeType="AAC013" editor="select" hidden="true"/>
	  <odin:gridColumn  header="参保身份" width="80" dataIndex="eac066" codeType="EAC066" editor="select" hidden="true"/>
	  <odin:gridColumn header="参保业务类型" width="120" dataIndex="aaa121_ac02" codeType="AAA121" editor="select" edited="false" />
	  <odin:gridColumn header="缴费业务类型" width="120" dataIndex="aaa121_ac20" codeType="AAA121" editor="select" edited="false" />
	  <odin:gridColumn header="操作日志ID" width="100"  dataIndex="opseno_ac02" edited="false" hidden="true" />
	  <odin:gridColumn header="操作日志ID" width="100"  isLast="true" dataIndex="opseno_20" edited="false" hidden="true"/>
	  </odin:gridColumnModel>
	  <odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>


<odin:editgrid property="ab01" applyTo="gridDiv_grid6" title="单位信息" width="780" height="350" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aab001"/>
  <odin:gridDataCol name="aab004"/>
  <odin:gridDataCol name="aae035"/>
  <odin:gridDataCol name="aae036"/>
  <odin:gridDataCol name="aae160"/>
  <odin:gridDataCol name="aae161" />
  <odin:gridDataCol name="aae011"/>
  <odin:gridDataCol name="aae012" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="单位编码" dataIndex="aab001" width="60" edited="false" hidden="false"/>
  <odin:gridColumn  header="单位名称" dataIndex="aab004" width="160" edited="false" />
  <odin:gridColumn  header="暂停日期" dataIndex="aae035" width="80" edited="false"/>
  <odin:gridColumn  header="暂停原因" dataIndex="aae160" width="110" edited="false" editor="text" />
  <odin:gridColumn  header="恢复日期" dataIndex="aae036" width="80" edited="false" editor="text"/>
  <odin:gridColumn  header="恢复原因" dataIndex="aae161" width="110" edited="false" editor="text"/>
  <odin:gridColumn  header="待遇暂停经办人" dataIndex="aae011" width="100" edited="false" editor="text"/>
  <odin:gridColumn  header="待遇暂停经办日期" dataIndex="aae012" width="100" edited="false" editor="text" />
  <odin:gridColumn  header="待遇恢复经办人" dataIndex="aae014" width="100" edited="false" editor="text"/>
  <odin:gridColumn  header="待遇恢复经办日期" dataIndex="aae015" width="100" edited="false" editor="text" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>


<odin:gridWithPagingTool property="ad13" applyTo="gridDiv_grid7"  title="财务支付信息" rowDbClick="showpayOriOpLog" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="470"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="opseno" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aaa121"/>
				<odin:gridDataCol name="ead031"/>
				<odin:gridDataCol name="ead185"/>
				<odin:gridDataCol name="ead151"/>
				<odin:gridDataCol name="sum"/>
				<odin:gridDataCol name="ead153"/>
				<odin:gridDataCol name="ead153"/>
				<odin:gridDataCol name="aae013"  isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header=""  dataIndex="opseno" width="100" hidden="true"/>
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="120"/>
				<odin:gridColumn  header="业务类型" dataIndex="aaa121" width="140"/>
				<odin:gridColumn  header="收支金额" dataIndex="ead031" width="60"/>
				<odin:gridColumn  header="收支时间" dataIndex="ead185" width="120"/>
				<odin:gridColumn  header="凭证号" dataIndex="ead151" width="60" hidden="true"/>
				<odin:gridColumn  header="凭证金额" dataIndex="sum" width="80" hidden="true"/>
				<odin:gridColumn  header="制证日期" dataIndex="ead153" width="60" hidden="true"/>
				<odin:gridColumn  header="备注" dataIndex="aae013" width="180" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>

<odin:editgrid property="tab8_grid" applyTo="gridDiv_grid8" title="被征地一次性筹资信息" width="780" height="100" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="bzdczje"/>
  <odin:gridDataCol name="sbjfbz"/>
  <odin:gridDataCol name="grcjtcz"/>
  <odin:gridDataCol name="tccwbz"/>
  <odin:gridDataCol name="tcgrcjtcz" />
  <odin:gridDataCol name="bcsbjf"/>
  <odin:gridDataCol name="bcgrcjtcz" />
  <odin:gridDataCol name="ylqbz" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="一次性筹资金额" dataIndex="bzdczje" width="100" edited="false" hidden="false"/>
  <odin:gridColumn  header="社保缴费补助" dataIndex="sbjfbz" width="100" edited="false" />
  <odin:gridColumn  header="个人、村集体出资额" dataIndex="grcjtcz" width="100" edited="false"/>
  <odin:gridColumn  header="被征地统筹财务补助" dataIndex="tccwbz" width="100" edited="false" editor="text" />
  <odin:gridColumn  header="被征地统筹个人村集体出资" dataIndex="tcgrcjtcz" width="100" edited="false" editor="text"/>
  <odin:gridColumn  header="被征地补差社保缴费补助" dataIndex="bcsbjf" width="100" edited="false" editor="text"/>
  <odin:gridColumn  header="被征地补差个人村集体出资" dataIndex="bcgrcjtcz" width="100" edited="false" editor="text"/>
    <odin:gridColumn  header="已领取社保缴费补助金额" dataIndex="ylqbz" width="100" edited="false" editor="text" isLast="true"/>
  
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="tab8_grid_1" applyTo="gridDiv_grid8_1"  title="享受待遇信息" width="780" height="150" autoFill="false" >
<odin:gridJsonDataModel>
<odin:gridDataCol name="aac001"/>
  <odin:gridDataCol name="eae007"/>
  <odin:gridDataCol name="eae008"/>
  <odin:gridDataCol name="aae116"/>
  <odin:gridDataCol name="aae145"/>
  <odin:gridDataCol name="aae008" />
  <odin:gridDataCol name="aae010"/>
  <odin:gridDataCol name="eaz049" />
  <odin:gridDataCol name="aae009" />
  <odin:gridDataCol name="eac014" />
  <odin:gridDataCol name="eac015" />
  <odin:gridDataCol name="aae019" />
  <odin:gridDataCol name="aaa037" />
  <odin:gridDataCol name="aae041" />
  <odin:gridDataCol name="aae042" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="人员ID" dataIndex="aac001" width="100" edited="false" />
  <odin:gridColumn  header="享受待遇时间" dataIndex="eae007" width="100" edited="false" />
  <odin:gridColumn  header="待遇终止时间" dataIndex="eae008" width="100" edited="false" />
  <odin:gridColumn  header="待遇状态" dataIndex="aae116" width="100" edited="false"/>
  <odin:gridColumn  header="发放方式" dataIndex="aae145" width="100" edited="false" editor="text" />
  <odin:gridColumn  header="发放银行" dataIndex="aae008" width="100" edited="false" editor="text"/>
  <odin:gridColumn  header="银行账号" dataIndex="aae010" width="100" edited="false" editor="text"/>
  <odin:gridColumn  header="开户银行名称" dataIndex="eaz049" width="100" edited="false" editor="text" hidden="true"/>
  <odin:gridColumn  header="收款人姓名" dataIndex="aae009" width="100" edited="false" editor="text" hidden="true"/>
  <odin:gridColumn  header="收款人地址" dataIndex="eac014" width="100" edited="false" editor="text" hidden="true"/>
  <odin:gridColumn  header="收款人地址" dataIndex="eac015" width="100" edited="false" editor="text" hidden="true"/>
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" width="100" edited="false" editor="text" />
  <odin:gridColumn  header="待遇明细项目" dataIndex="aaa037" width="150" edited="false" editor="text" />
  <odin:gridColumn  header="待遇明细开始时间" dataIndex="aae041" width="100" edited="false" editor="text" />
  <odin:gridColumn  header="待遇明细结束时间" dataIndex="aae042" width="100" edited="false" editor="text" isLast="true"/>
  
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="tab8_grid_2" applyTo="gridDiv_grid8_2" title="待遇发放信息"  width="780" height="150" autoFill="false" >
<odin:gridJsonDataModel>
<odin:gridDataCol name="eaz047"/>
  <odin:gridDataCol name="eae014"/>
  <odin:gridDataCol name="eac046"/>
  <odin:gridDataCol name="aae145"/>
  <odin:gridDataCol name="aae008" />
  <odin:gridDataCol name="aae010"/>
  <odin:gridDataCol name="eaz049" />
  <odin:gridDataCol name="aae009" />
  <odin:gridDataCol name="eac014" />
  <odin:gridDataCol name="eac015" />
  <odin:gridDataCol name="aae002"  isLast="true"/>
<!--  <odin:gridDataCol name="aaa037" />-->
<!--  <odin:gridDataCol name="aae019"/>-->
<!--  <odin:gridDataCol name="eac064" isLast="true"/>-->
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="ID" dataIndex="eaz047" width="100" edited="false" editor="text" hidden="true"/>
  <odin:gridColumn  header="待遇支付类型" dataIndex="eae014" width="100" edited="false" hidden="false"/>
  <odin:gridColumn  header="支付金额" dataIndex="eac046" width="100" edited="false" />
  <odin:gridColumn  header="支付方式" dataIndex="aae145" width="100" edited="false"/>
  <odin:gridColumn  header="发放银行" dataIndex="aae008" width="100" edited="false" editor="text"/>
  <odin:gridColumn  header="银行账号" dataIndex="aae010" width="100" edited="false" editor="text"/>
  <odin:gridColumn  header="开户银行名称=" dataIndex="eaz049" width="100" edited="false" editor="text" hidden="true"/>
  <odin:gridColumn  header="收款人姓名" dataIndex="aae009" width="100" edited="false" editor="text" hidden="true"/>
  <odin:gridColumn  header="收款人地址" dataIndex="eac014" width="100" edited="false" editor="text" hidden="true"/>
  <odin:gridColumn  header="收款人地址" dataIndex="eac015" width="100" edited="false" editor="text" hidden="true"/>
  <odin:gridColumn  header="支付年月" dataIndex="aae002" width="100" edited="false" editor="text" isLast="true"/>
<!--  <odin:gridColumn  header="待遇明细项目" dataIndex="aaa037" width="150" edited="false" editor="text" hidden="true"/>-->
<!--  <odin:gridColumn  header="待遇明细金额" dataIndex="aae019" width="100" edited="false" editor="text" hidden="true"/>-->
<!--  <odin:gridColumn  header="支付年月" dataIndex="eac064" width="100" edited="false" editor="text" isLast="true"/>-->
  
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>

<!-- <odin:editgrid  property="account" applyTo="gridDiv_grid9_2"  autoFill="false" title="人员历史参保信息" width="784" height="220">
		<odin:gridJsonDataModel>
			 <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="aaz001"/>
	  <odin:gridDataCol name="aae140"/>
	  <odin:gridDataCol name="eac070"/>
	    <odin:gridDataCol name="ezd001"/>
	  <odin:gridDataCol name="aac008"/> 
	  <odin:gridDataCol name="aac031"/>	  
	  <odin:gridDataCol name="aac033" /> 
	   <odin:gridDataCol name="aab050" /> 
	  <odin:gridDataCol name="aae041" /> 
	    <odin:gridDataCol name="aae043" /> 
	      <odin:gridDataCol name="aae044" /> 
	  	  <odin:gridDataCol name="aae042" /> 
	 <odin:gridDataCol name="aaa121_ac20" />
		<odin:gridDataCol name="aaa121_ac02" />
	  <odin:gridDataCol name="aic020"/>
	  <odin:gridDataCol name="aaz289"/> 
	  <odin:gridDataCol name="aab033"/>
	  <odin:gridDataCol name="aic001"/>
	  <odin:gridDataCol name="aac013"/>
	  <odin:gridDataCol name="eac066"/>
	  <odin:gridDataCol name="aab004" />
	  <odin:gridDataCol name="opseno_ac02" />
	  <odin:gridDataCol name="opseno_ac20" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridColumn header="参保业务类型" width="120" dataIndex="aaa121_ac02" codeType="AAA121" editor="select" edited="false" />
	 <odin:gridColumn header="缴费业务类型" width="120" dataIndex="aaa121_ac20" codeType="AAA121" editor="select" edited="false" />
	  <odin:gridColumn  id="yes" header="险种" width="80" codeType="AAE140" editor="select" edited="false" dataIndex="aae140" />
	  <odin:gridColumn  header="特殊标志" width="80" dataIndex="ezd001" codeType="EZD001" editor="select"/>
	  	  <odin:gridColumn  header="缴费比例" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
	  <odin:gridColumn  header="待遇享受状态" width="80" dataIndex="eac070" codeType="EAC070" editor="select" edited="false"/>
	  <odin:gridColumn  header="人员参保状态" width="80" dataIndex="aac008" codeType="AAC008" editor="select" edited="false"/>
	  <odin:gridColumn  header="缴费状态" width="62" dataIndex="aac031" codeType="AAC031" editor="select" edited="false"/>
	  <odin:gridColumn  header="首次参保时间" width="80" dataIndex="aac033"  edited="true"/>
	  <odin:gridColumn  header="参保日期"  width="80" dataIndex="aab050" edited="false" hidden="false"/>
		  <odin:gridColumn  header="参保关系开始日期"  width="80" dataIndex="aae041" edited="false"/>
	  <odin:gridColumn  header="参保关系结束日期"  width="80" dataIndex="aae043" edited="false"/>
	   <odin:gridColumn  header="缴费关系开始日期"  width="80" dataIndex="aae042" edited="false"/>
	  <odin:gridColumn  header="缴费关系结束日期"  width="80" dataIndex="aae044" edited="false"/>
	    <odin:gridColumn  header="视同缴费月数" width="80" dataIndex="aic001" />
	  <odin:gridColumn  header="缴费基数" width="60" dataIndex="aic020" edited="false"/>
  <odin:gridColumn   header="组织ID" width="70" dataIndex="aaz001" edited="false" hidden="true"/>
	  <odin:gridColumn   header="人员ID" width="70" dataIndex="aac001" edited="true" hidden="true"/>
	  <odin:gridColumn  header="征收方式" width="120" dataIndex="aab033" codeType="AAB033" editor="select" edited="false" hidden="true"/>
	  <odin:gridColumn  header="用工形式" width="80" dataIndex="aac013" codeType="AAC013" editor="select" hidden="true"/>
	  <odin:gridColumn  header="参保身份" width="80" dataIndex="eac066" codeType="EAC066" editor="select" hidden="true"/>
	  <odin:gridColumn  header="参保单位" width="200" dataIndex="aab004" />
	   <odin:gridColumn header="操作日志ID" width="100"  dataIndex="opseno_ac02" edited="false" hidden="true" />
	  <odin:gridColumn header="操作日志ID" width="100"  isLast="true" dataIndex="opseno_20" edited="false" hidden="true"/>

		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid> -->


<!--  
<odin:editgrid property="grid5" applyTo="gridDiv_grid5_2" title="养老保险个人实时账户" autoFill="false"  width="786" height="150">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aae240" />
  <odin:gridDataCol name="eac047" />
  <odin:gridDataCol name="aae238" />
  <odin:gridDataCol name="aae100" />
  <odin:gridDataCol name="aae206" />
  <odin:gridDataCol name="aae237" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="账户金额" width="100" dataIndex="aae240" />
  <odin:gridColumn  header="累计缴费月数" width="100" dataIndex="eac047" />
  <odin:gridColumn  header="本金" width="100" dataIndex="aae238" />
  <odin:gridColumn  header="当前有效标志" width="80" dataIndex="aae100" codeType="AAE100" editor="select" edited="false"/>
  <odin:gridColumn  header="账户建立年月" width="80" dataIndex="aae206" />
  <odin:gridColumn  header="账户终结日期" width="100" dataIndex="aae237" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
-->

<!-- 
	<odin:editgrid property="grid6" applyTo="gridDiv_grid8" title="医保黑名单信息" autoFill="false"  width="780" height="300">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="eaz025" />
  <odin:gridDataCol name="eaa033" />
  <odin:gridDataCol name="eaa034" />
  <odin:gridDataCol name="eaz026" />
  <odin:gridDataCol name="aae011" />
  <odin:gridDataCol name="aae036" />
  <odin:gridDataCol name="aae014" />
  <odin:gridDataCol name="aae015" />
  <odin:gridDataCol name="aae016" /> 
  <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="大险种类型" width="100" dataIndex="eae020" codeType="EAE020" editor="select" edited="false"/>
  <odin:gridColumn  header="人员黑名单类型" width="100" dataIndex="eaz025" codeType="EAZ025" editor="select" edited="false"/>
  <odin:gridColumn  header="开始时间" width="120" dataIndex="eaa033"/>
  <odin:gridColumn  header="结束时间" width="120" dataIndex="eaa034"/>
  <odin:gridColumn  header="人员黑名单状态" width="100" dataIndex="eaz026" codeType="EAZ026" editor="select" edited="false"/>
  <odin:gridColumn  header="经办人" width="70" dataIndex="aae011" />
  <odin:gridColumn  header="经办时间" width="120" dataIndex="aae036" />
  <odin:gridColumn  header="复核人" width="80" dataIndex="aae014" />
  <odin:gridColumn  header="复核时间" width="80" dataIndex="aae015" />
  <odin:gridColumn  header="复核标志" width="80" dataIndex="aae016" codeType="AAE016" editor="select" edited="false"/>
  <odin:gridColumn  header="备注" width="100" dataIndex="aae013" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>	

<odin:editgrid property="grid13" applyTo="gridDiv_grid13" title="特殊黑名单信息" autoFill="false"  width="780" height="200">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="eaz025" />
  <odin:gridDataCol name="eaa033" />
  <odin:gridDataCol name="eaa034" />
  <odin:gridDataCol name="eaz026" />
  <odin:gridDataCol name="aae011" />
  <odin:gridDataCol name="aae036" />
  <odin:gridDataCol name="aae014" />
  <odin:gridDataCol name="aae015" />
  <odin:gridDataCol name="aae016" /> 
  <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="大险种类型" width="100" dataIndex="eae020" codeType="EAE020" editor="select" edited="false"/>
  <odin:gridColumn  header="人员黑名单类型" width="120" dataIndex="eaz025" codeType="EAZ025" editor="select" edited="false"/>
  <odin:gridColumn  header="开始时间" width="120" dataIndex="eaa033"/>
  <odin:gridColumn  header="结束时间" width="120" dataIndex="eaa034"/>
  <odin:gridColumn  header="人员黑名单状态" width="100" dataIndex="eaz026" codeType="EAZ026" editor="select" edited="false"/>
  <odin:gridColumn  header="经办人" width="70" dataIndex="aae011" />
  <odin:gridColumn  header="经办时间" width="120" dataIndex="aae036" />
  <odin:gridColumn  header="复核人" width="80" dataIndex="aae014" />
  <odin:gridColumn  header="复核时间" width="80" dataIndex="aae015" />
  <odin:gridColumn  header="复核标志" width="80" dataIndex="aae016" codeType="AAE016" editor="select" edited="false"/>
  <odin:gridColumn  header="备注" width="100" dataIndex="aae013" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="grid7" applyTo="gridDiv_grid7" title="人员医疗保险待遇支付台账信息" counting="true" 
grouping="true" groupCol="aka030" autoFill="false"  width="782" height="426">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaz107name" />
  <odin:gridDataCol name="aka030" />
  <odin:gridDataCol name="aka130" />
  <odin:gridDataCol name="aae030" /> 
  <odin:gridDataCol name="aaz216" /> 
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="ekc005" />
  <odin:gridDataCol name="akb081" /> 
  <odin:gridDataCol name="eke060" />
  <odin:gridDataCol name="ake051" />
  <odin:gridDataCol name="akc264" />
  <odin:gridDataCol name="ake039" />
  <odin:gridDataCol name="ake043" />
  <odin:gridDataCol name="ake035" />
  <odin:gridDataCol name="ake029" />
  <odin:gridDataCol name="eke024" />
  <odin:gridDataCol name="akb067" />
  <odin:gridDataCol name="ake034" />
  <odin:gridDataCol name="elc007" />
  <odin:gridDataCol name="eke080" />
  <odin:gridDataCol name="ake010" />
  <odin:gridDataCol name="akc196" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="就诊医院" width="100" dataIndex="aaz107name" />
  <odin:gridColumn  header="结算类型" width="80" dataIndex="aka030" editor="select"  codeType="AKA030" edited="false"/>
  <odin:gridColumn  header="医疗类别" width="80" dataIndex="aka130"  codeType="AKA130" editor="select" edited="false"/>
  <odin:gridColumn  header="交易号" width="110" dataIndex="aaz216" renderer="changeToUrl2"/>
  <odin:gridColumn  header="开始日期" width="80" dataIndex="aae030" />
  <odin:gridColumn  header="终止日期" width="80" dataIndex="aae031" />
  <odin:gridColumn  header="卡付" width="70" dataIndex="ake034" countType="sum" summaryRenderer="odin.defaultSumRender"/>
  <odin:gridColumn  header="出院疾病名称" width="90" dataIndex="ekc005" />
  <odin:gridColumn  header="费用总额" width="80" dataIndex="akb081" /> 
  <odin:gridColumn  header="自理费用" width="80" dataIndex="eke060" />
  <odin:gridColumn  header="自费金额" width="80" dataIndex="ake051" />
  <odin:gridColumn  header="可报费用" width="80" dataIndex="akc264" />  
  <odin:gridColumn  header="统筹基金支出" width="80" dataIndex="ake039" />
  <odin:gridColumn  header="专项医疗基金" width="80" dataIndex="ake043" />
  <odin:gridColumn  header="补助基金支出" width="80" dataIndex="ake035" />
  <odin:gridColumn  header="大额救助医疗基金支出" width="100" dataIndex="ake029" />
  <odin:gridColumn  header="劳模补助支出" width="80" dataIndex="eke024" />
  <odin:gridColumn  header="个人现金支付" width="90" dataIndex="akb067"/>
  <odin:gridColumn  header="医保实际报销费用" width="90" dataIndex="elc007" />
  <odin:gridColumn  header="民政基金支出" width="90" dataIndex="eke080" />
  <odin:gridColumn  header="就诊结算日期" width="80" dataIndex="ake010" />
  <odin:gridColumn  header="出院诊断病种编码" width="108" dataIndex="akc196" isLast="true"/>  
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:gridSelectColJs name="eaz079" codeType="EAZ079" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa156" codeType="AAA156" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac100" codeType="EAC100" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz076" codeType="EAZ076" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz077" codeType="EAZ077" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
<odin:editgrid property="grid10" applyTo="gridDiv_grid10" title="公安信息" autoFill="false"  width="786" height="200">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aae001" />   
  <odin:gridDataCol name="aac003" /> 
  <odin:gridDataCol name="eaz077"/>
  <odin:gridDataCol name="eaz076"/>
  <odin:gridDataCol name="eab009"/>
  <odin:gridDataCol name="eac088"/>
  <odin:gridDataCol name="eaz079"/>  
  <odin:gridDataCol name="eac100" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="年度" width="60" dataIndex="aae001" edited="false"/>
  <odin:gridColumn  header="姓名" width="100" dataIndex="aac003" edited="false"/>
  <odin:gridColumn  header="街路巷" width="100" dataIndex="eaz077" codeType="EAZ077" editor="select" edited="false"/>
  <odin:gridColumn  header="街村委会(村编码)" width="110" dataIndex="eaz076"  codeType="EAZ076" editor="select"  edited="false"/>
  <odin:gridColumn  header="街道" width="110" dataIndex="eab009"  codeType="EAB009" editor="select"  edited="false"/>
  <odin:gridColumn  header="户号" width="80" dataIndex="eaz088" edited="false"/>
  <odin:gridColumn  header="户别" width="100" dataIndex="eaz079" codeType="EAZ079" editor="select" edited="false"/>
  <odin:gridColumn  header="与户主关系" width="100" dataIndex="aaa156" codeType="AAA156" editor="select" edited="false" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:gridSelectColJs name="eac094" codeType="EAC094" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac048" codeType="EAC048" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac095" codeType="EAC095" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac096" codeType="EAC096" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac097" codeType="EAC097" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac098" codeType="EAC098" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz080" codeType="EAZ080" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac114" codeType="EAC114" ></odin:gridSelectColJs>
<odin:editgrid property="grid11" applyTo="gridDiv_grid11" title="居民医疗年度参保信息" autoFill="false"  width="786" height="296">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aae001" />
  <odin:gridDataCol name="aae140" />
  <odin:gridDataCol name="eac094" />
  <odin:gridDataCol name="eac048" />
  <odin:gridDataCol name="eac095" />
  <odin:gridDataCol name="eac096" />
  <odin:gridDataCol name="eac097" />
  <odin:gridDataCol name="eac098" />
  <odin:gridDataCol name="eaz080" />
  <odin:gridDataCol name="eac114" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="年度" width="50" dataIndex="aae001" />
  <odin:gridColumn  header="险种信息" width="140" dataIndex="aae140"  codeType="AAE140" editor="select" edited="false"/>
  <odin:gridColumn  header="征地" width="60" dataIndex="eac094"  codeType="EAC094" editor="checkbox" edited="false"/>
  <odin:gridColumn  header="低保" width="60" dataIndex="eac048"  codeType="EAC048" editor="select" edited="false"/>
  <odin:gridColumn  header="独生子女" width="70" dataIndex="eac095"  codeType="EAC095" editor="checkbox" edited="false"/>
  <odin:gridColumn  header="复原军人" width="70" dataIndex="eac096"  codeType="EAC096"  editor="checkbox" edited="false"/>
  <odin:gridColumn  header="民办退休教师" width="80" dataIndex="eac097"  codeType="EAC097"  editor="checkbox" edited="false"/>
  <odin:gridColumn  header="劳模" width="60" dataIndex="eac098"  codeType="EAC098"  editor="checkbox" edited="false"/>
  <odin:gridColumn  header="缴费" width="60" dataIndex="eaz080"  codeType="EAZ080" editor="select" edited="false"/>
  <odin:gridColumn  header="业务分类" width="80" dataIndex="eac114"  codeType="EAC114" editor="select" isLast="true" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>	
 -->

</form>
</odin:base>
<script>
	Ext.onReady(function(){
	    Ext.getCmp('mygroupBox2').show();
	    Ext.getCmp('mygroupBox1').show();
	    document.all.aac001.value='<%=request.getParameter("aac001")%>';
	    var aac001=document.all.aac001.value;
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }
		getMedicalYearPara(getMedicalYearParaSuccess,getMedicalYearParaFail);	
	});
</script>
</body>
</html>
<tags:SysCalControl/>

