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
%>
<odin:head/>
<tags:SysParam />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="getRescueObjectStub.js"></script>
<script type="text/javascript" src="getAbnormalInsureStub.js"></script>
<script type="text/javascript" src="getPeopleArchiveQueryStub.js"></script>
<script type="text/javascript" src="getPeopleInsuranceInfoStub.js"></script>
<script type="text/javascript" src="medicalQuery.js"></script>
<script type="text/javascript" src="getPersonnelShuXingStub.js"></script>
<script type="text/javascript" src="getPersonJbInfoStub.js"></script>
<script type="text/javascript" src="getMedicalInsureKeyAndValueStub.js"></script>
<script type="text/javascript" src="getReceiveCardInfoStub.js"></script>
<script type="text/javascript" src="queryByYearStub.js"></script>
<script type="text/javascript" src="getMedicalTreatmentInfoStub.js"></script>
<script type="text/javascript" src="getMedicalInfoStub.js"></script>
<script type="text/javascript" src="getAccountInfoStub.js"></script>
<script type="text/javascript" src="getPersonAccountInfoStub.js"></script>
<script type="text/javascript" src="getAccountInfoStub.js"></script>
<script type="text/javascript" src="getBlacklistInfoStub.js"></script>
<script type="text/javascript" src="getMedicalFreeInfoStub.js"></script>
<script type="text/javascript" src="getAccountSumStub.js"></script>
<script type="text/javascript" src="getPersonnelPropertyStub.js"></script>
<script type="text/javascript" src="getPersonnelBasicInfoStub.js"></script>
<script type="text/javascript" src="getPersonnelInsuranceInfoStub.js"></script>


<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
 
<odin:tab id="tab" width="100%" height="770" tabchange="change">
   <odin:tabModel>
       <odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="年度医疗累计信息" id="tab2"></odin:tabItem>
       <odin:tabItem title="待遇享受明细" id="tab3"></odin:tabItem>
       <odin:tabItem title="医保账户明细" id="tab4" ></odin:tabItem>
       <odin:tabItem title="医保报销明细" id="tab5"></odin:tabItem>
        <odin:tabItem title="卡信息明细" id="tab7"  ></odin:tabItem>
       <odin:tabItem title="医保黑名单" id="tab6" ></odin:tabItem>
       <odin:tabItem title="非正常户信息" id="tab8" ></odin:tabItem>
       <odin:tabItem title="大病无忧参保查询" id="tab9" isLast="true"></odin:tabItem>
   </odin:tabModel>
   <odin:tabCont itemIndex="tab1" className="">
   
   <tags:BasicEmpInfo  onPersonSelected="getPersonnelPropertys"  onPersonCleared="qingKong"/>
        <div id="basicinfo">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
					<odin:textEdit property="aae135" label="证件号码" maxlength="18" readonly="true"
						 />
					<odin:textEdit property="aac003" label="姓名" maxlength="50" readonly="true"
						 />
					<odin:select property="aaa029" label="证件类型"  readonly="true"  size="24"
						 codeType="AAA029" />
				</tr>
				<tr>
					<odin:select property="aac004" label="性别"  readonly="true"  size="24"
						codeType="AAC004" />
					<odin:dateEdit property="aac006_str" label="出生日期"  size="24"  readonly="true"/> 
					<odin:select property="aac005" label="民族"  readonly="true"   size="24"
						 codeType="AAC005" />
				</tr>
				<tr>
					<odin:select property="aac009" label="户口性质"  size="24"  readonly="true"
						 codeType="AAC009" />
					<odin:textEdit property="aac010" label="户口所在地" maxlength="100" readonly="true"/>
					<odin:select property="aac011" label="文化程度"  size="24" codeType="AAC011" readonly="true"/>
				</tr>
				<tr>
					<odin:dateEdit property="aac007_str" label="参加工作日期"  readonly="true"  size="24" />
					<odin:select property="aae147" label="本人定居生活地" codeType="AAE147" readonly="true"  size="24"/>
					<odin:select property="aac012" label="个人身份"   size="24" readonly="true" codeType="AAC012" />
				</tr>
				<tr>
				<odin:select property="aab301" label="所属行政区代码" codeType="AAB301" readonly="true"  size="24"
						 />
					<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" readonly="true"  size="24" />
					<odin:select property="eab030" label="所属社区/村" codeType="EAB030" readonly="true"  size="24" />
				
				</tr>
				<tr>
					<odin:select property="aac014" label="专业技术职务" codeType="AAC014" readonly="true"  size="24" />
					<odin:select property="aac015" label="国家职业资格等级" codeType="AAC015" readonly="true"  size="24" />
					<odin:select property="aac020" label="行政职务(级别)" codeType="AAC020" readonly="true"  size="24" />
				</tr>
				<tr>
					<odin:select property="aac017" label="婚姻状况" codeType="AAC017" readonly="true"  size="24"/>
					<odin:textEdit property="aab401" label="户籍证明编号" maxlength="20" readonly="true"/>
					<td colspan="2" align="center">
						<table>
							<tr>
								<odin:textEdit property="aae005_1" label="联系电话(固话)"
								               size="6" maxlength="4" value="0573"   readonly="true"  />
								<td nowrap>-</td>
								<odin:numberEdit property="aae005_2" maxlength="8" size="14"  readonly="true"  />
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<odin:numberEdit property="eac101" label="手机" maxlength="11" readonly="true"/>
					<odin:textEdit property="aae007" label="邮政编码" maxlength="6" readonly="true"/>
					<odin:textEdit property="eac149" label="社会保障卡号" maxlength="20" readonly="true"/>
				</tr>
				<tr>
					<odin:textEdit property="aae159" label="联系电子邮箱" readonly="true"/>
					<odin:textEdit property="aae006" label="地址" maxlength="100" size="" readonly="true"
						colspan="4" />
				</tr>
				<tr>
					<odin:select property="hkc326" label="救助对象" codeType="HKC326" readonly="true" onchange="getHkc327"></odin:select>
			  		<odin:select property="hkc327" label="救助具体对象" codeType="HKC327" readonly="true"></odin:select>
			  		<odin:textEdit property="aac001_old" label="人员内码" maxlength="20" readonly="true" />
				</tr>
				<tr>
				   <odin:select property="akc058" label="人员异常标志"  readonly="true" codeType="AKC058" />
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
					<odin:select property="eac145" label="双缴双保标识" codeType="EAC145"  size="24"
						readonly="true"  />
					<odin:select property="eac125" label="农婚知青标识" codeType="EAC125"  size="24"
						readonly="true"  />
					<odin:select property="eac146" label="协议参保标识" codeType="EAC146"  size="24"
						readonly="true"  />
				</tr>
				<tr>
					<odin:select property="eac147" label="征地人员标识" codeType="EAC147"  size="24"
						readonly="true"  />
					<odin:select property="aaa154" label="荣誉级别" codeType="AAA154"  size="24"
						readonly="true"  />
					<odin:textEdit property="aac054_str" label="荣誉年月" 
						readonly="true"  />
				</tr>
				<tr>
					<odin:select property="eac148" label="居保标识" codeType="EAC148"  size="24"
						readonly="true"  />
					<odin:select property="aac019" label="特殊工种" codeType="AAC019"  size="24"
						readonly="true"  />
					<odin:textEdit property="eac065" label="特殊工种月数" maxlength="2"   
						readonly="true"  />
				</tr>
				<tr>
						<odin:select property="akc021_str" label="医疗人员类别" codeType="AKC021"  size="24"
						readonly="true" />
					<odin:select property="aaa152" label="军转级别" codeType="AAA152"  size="24"
						readonly="true" />
					<odin:textEdit property="aac022" label="军龄" readonly="true"
						 />
				</tr>
				<tr>
					<odin:select property="eac144" label="减免人员标识" codeType="EAC144"  size="24"
						readonly="true"  />
					<odin:select property="eac075" label="公务员标记" codeType="EAC075"  size="24"
						readonly="true"  />
					<odin:select property="eac089" label="从业状态" codeType="EAC089"  size="24"
						readonly="true" />
				</tr>
				<tr>
					<odin:select property="eac077" label="二乙" codeType="EAC077"  size="24"
						readonly="true"  />
					<odin:select property="eac078" label="建国前老工人" codeType="EAC078"  size="24"
						readonly="true" />
					<odin:select property="aac085" label="原工商业者" codeType="AAC085"  size="24"
						readonly="true"  />
				</tr>			   			   			   		      		   
			</table>
		</div>
		  <odin:hidden property="akc021"/>
	 <!--	
	<div id="choose">
	        <table align="center">
	           <tr>   
	              <td><input type="checkbox" name="currentInsure" checked='checked' onclick="changeCurrentInsure()"/><font size="2">当前参保缴费情况&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>    
	              <td><input type="checkbox" name="currentAndHistoryInsure" onclick="changeCurrentAndHistoryInsure()"/><font size="2">参保险种(含多次中断)信息&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>
	              <td><input type="checkbox" name="retireInsure" onclick="changeRetireInsure()"/><font size="2"/>退休险种情况&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>
	              <td><input type="checkbox" name="allInsure"  onclick="changeAllInsure()"/><font size="2">全部(包括终止)</font></td>
	           </tr>
	        </table>			
		</div>
		-->
		<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox1" title="人员基本信息" collapsible="true"></odin:groupBoxNew>
		<odin:groupBoxNew contentEl="specificinfo" property="mygroupBox2" title="人员特殊属性信息" collapsible="true"></odin:groupBoxNew>
		
	
	 <!--		<odin:groupBoxNew contentEl="choose" property="mygroupBox3" title="险种查询选择信息" collapsible="true"></odin:groupBoxNew>
		-->
        <table><tr><td><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab2" className="">
	   <odin:groupBox title="年度选择">
			<table border="0" id="myform1"  width="70%"  cellpadding="0" cellspacing="0">
			   <odin:hidden property="aac001" />
			   <tr>
                  <td><odin:textEdit property="year" label="年度" maxlength="4" size="15" required="true"/></td>
                  <td><odin:select property="eae020" label="险种类型"  data="['20', '统帐二'],['24', '统帐一'],['27', '老办法'],['29', '单统'],['31', '离休']  "  size="15"/></td>
                  <td><odin:button handler="queryByYearEke" text="查询" /></td>
			   </tr>
			</table>
      </odin:groupBox>
	  <odin:groupBox title="人员年度医疗累计信息">
	  <table border="0" id="myform3" align="center" width="100%"  cellpadding="0" cellspacing="0">		  
<tr>
<odin:textEdit property="ekc099111"  label="累计列入统筹基数" size="18"  readonly="true"/>
<odin:textEdit property="ekc094"  label="自负累计" size="18" readonly="true"/>          
<odin:textEdit property="ekc096"  label="冲抵包干费" size="18" readonly="true"/>	

</tr>
<tr>
<odin:textEdit property="ekc098"  label="门诊次数" size="18" readonly="true"/>    		     
<odin:textEdit property="ekc100"  label="门诊医保费用累计" size="18" readonly="true"/> 
<odin:textEdit property="ekc102"  label="门诊自负累计" size="18" readonly="true"/>
</tr>
<tr>
<odin:textEdit property="ekc101"  label="门诊起付线累计" size="18" readonly="true"/> 			   
<odin:textEdit property="ekc105111"  label="医疗补助累计起付" size="18" readonly="true"/>  
<odin:textEdit property="akc200111"  label="住院次数" size="18" readonly="true"/> 

</tr>
<tr>
<odin:textEdit property="ekc200"  label="住院医保累计" size="18" readonly="true"/>
<odin:textEdit property="ekc202"  label="住院自负累计" size="18" readonly="true"/>
<odin:textEdit property="ekc201"  label="住院起付线累计" size="18" readonly="true"/> 
</tr>

<tr>

<odin:textEdit property="ekc097"  label="规定病次数" size="18"  readonly="true"/>	
<odin:textEdit property="ekc103"  label="规定病医保费用累计" size="18" readonly="true"/> 
<odin:textEdit property="ekc104"  label="规定病自负累计" size="18" readonly="true"/>			   
</tr>
<tr>
<odin:textEdit property="ekc095"  label="家庭病床次数" size="18" readonly="true"/>
<odin:textEdit property="ekc203"  label="家庭病床医保费用累计" size="18" readonly="true"/>	
<odin:textEdit property="ekc204"  label="家庭病床自负累计" size="18" readonly="true"/>
</tr>
<tr>
<odin:textEdit property="ake092"  label="统筹基金累计支付" size="18" readonly="true"/>
<odin:textEdit property="ekb002"  label="公务员补助支付累计" size="18" readonly="true"/>		   
<odin:textEdit property="ekb005"  label="单位补助累计" size="18" readonly="true"/>	  
</tr>
<tr>
<odin:textEdit property="ekb003eryi"  label="二乙基金累计支付" size="18" readonly="true"/>
<odin:textEdit property="ekb004"  label="劳模基金支付累计" size="18" readonly="true"/>		     		     	   
<odin:textEdit property="ekb003lixiu"  label="离休基金累计支付" size="18" readonly="true"/>
</tr>
<tr>
<odin:textEdit property="ekb007"  label="医疗救助累计支付" size="18" readonly="true"/>
<odin:textEdit property="ekb008"  label="优抚补助累计支付" size="18" readonly="true"/>
<odin:textEdit property="ekb013"  label="残联补助累计支付" size="18" readonly="true"/>
</tr>
<tr>

<odin:textEdit property="zhzc"  label="个人账户支付累计"  size="18" readonly="true"/> 
<odin:textEdit property="sbzf"  label="社保支付累计"  size="18" readonly="true"/>
<odin:textEdit property="ekb001"  label="补充支付累计" size="18" readonly="true"/>


</tr>
<tr>
<odin:textEdit property="ekc018"  label="工会互助累计进入"  size="18" readonly="true"/> 
<odin:textEdit property="ekb018"  label="工会互助累计支付"  size="18" readonly="true"/>
<odin:textEdit property="ake063"  label="大病无忧责任一进入额累计"  size="18" readonly="true"/>
</tr>
<tr>
<odin:textEdit property="ake064"  label="大病无忧责任一支付额累计"  size="18" readonly="true"/> 
<odin:textEdit property="ake065"  label="大病无忧责任二进入额累计"  size="18" readonly="true"/>
<odin:textEdit property="ake066"  label="大病无忧责任二支付额累计"  size="18" readonly="true"/>
</tr>
			   	   			   			   	   
		    </table>
	  </odin:groupBox> 
   </odin:tabCont>
   <odin:tabCont itemIndex="tab3" className="">
        <odin:gridSelectColJs name="akc021" codeType="AKC021" ></odin:gridSelectColJs>	
          <odin:gridSelectColJs name="eae020" codeType="eae020" ></odin:gridSelectColJs>	
	    <odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>
	    
	    <odin:gridSelectColJs name="aae011" codeType="AAE011" ></odin:gridSelectColJs>		
		<odin:editgrid property="kc51" title="明细信息" topBarId="myToolBar" autoFill="false" width="780" height="360" >
			<odin:gridJsonDataModel >
			  	<odin:gridDataCol name="akc021"/>
			  	<odin:gridDataCol name="eae020"/>
			  	<odin:gridDataCol name="aae030"/>
			  	<odin:gridDataCol name="aae031"/>
			  	<odin:gridDataCol name="aae100"/>
			  	<odin:gridDataCol name="aae011"/>
			  	<odin:gridDataCol name="aae036" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			    <odin:gridRowNumColumn />
				<odin:gridColumn  header="险种类型" dataIndex="eae020" editor="select" codeType="EAE020" edited="false"  width="100"/>
				<odin:gridColumn  header="待遇类别" dataIndex="akc021" editor="select" codeType="AKC021" edited="false" width="160"/>
			
				<odin:gridColumn  header="待遇开始时间" dataIndex="aae030"  width="100"/>
				<odin:gridColumn  header="待遇结束时间" dataIndex="aae031"  width="100"/>
				<odin:gridColumn  header="待遇期内状态"    dataIndex="aae100" editor="select" edited="false" codeType="AKC021" width="100" />
				<odin:gridColumn  header="经办人" dataIndex="aae011" width="80" editor="select" codeType="AAE011" edited="false" />
				<odin:gridColumn  header="经办时间" dataIndex="aae036"  width="140" isLast="true"/>
			</odin:gridColumnModel>
				<odin:gridJsonData>
					{
				 		data:[]	
					}
				</odin:gridJsonData>
		</odin:editgrid>   
   </odin:tabCont>
   <odin:tabCont itemIndex="tab4" className="">
      <br>
      <odin:groupBox title="账户信息">
			<table>
			   <tr>
			     <td width="24%" align="right">
			       <font size="2" color="red">&nbsp;&nbsp;&nbsp;账户余额:</font><label id="citymoney" ></label>
			     </td>
			   </tr>
			</table>
	  </odin:groupBox> 
      <odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
	   <odin:gridSelectColJs name="aaa097" codeType="AAA097" ></odin:gridSelectColJs>
	   
	   <iframe frameborder='0' id="iframe" width='100%' height='450'></iframe>
   </odin:tabCont>
   
   <odin:tabCont itemIndex="tab5" className="">
       <odin:groupBox title="查询条件">
			<table border="0" id="myform1" align="center" width="98%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:textEdit property="eke054" label="年度" maxlength="4" size="16"/> 
			     <td colspan="3">
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="ake010beg" label="结算时间"  onchange="changeAae010beg(this)" size="10"/>
			              <td>----</td>
			              <odin:dateEdit property="ake010end" size="10" onchange="changeAae010end(this)"/>
			           </tr>
			        </table>
			     </td>
			     <odin:select property="bxfs" editor="true" data="['1','门诊'],['2','住院'] ,['3','门诊规定病'],['4','家庭病床']"  label="业务类型" colspan="3" size="13"></odin:select>   	                 
			     <td align="right"><odin:button text="查询"  handler="getMedicalAccountInfoByCondition"/></td>  
			   </tr> 
			   <tr> 
			      <odin:select property="aka030" label="结算类型" codeType="AKA030" filter="AAA102 in ('1','2')" size="13"/> 
			      <td>
			        <table align="center">
			           <tr>
			              <odin:select property="eke0201" label="险种类型"  data="['20','统帐二'],['24','统帐一'],['27','老办法'],['29','单统'],['31','离休']"  size="13"/>
			           </tr>
			        </table>	
			        </td>
			        <td > <odin:select property="aka0771" label="退费标志"  codeType="AKA077"    size="13"/></td>		      
			        <td><odin:select property="ectoken" label="结算渠道"  data="['0','市民卡'],['1','电子凭证']"  size="13"/></td>
			        
			   </tr>	  		   
			</table>
	    </odin:groupBox>    
        <table><tr><td><div id="gridDiv_grid7"></div></td></tr></table>
   </odin:tabCont>
      <odin:tabCont itemIndex="tab6" className="">
        <table><tr><td><div id="gridDiv_grid8"></div></td></tr></table>
   </odin:tabCont> 
   <odin:tabCont itemIndex="tab7" className="">
        <table><tr><td><div id="gridDiv_grid9"></div></td></tr></table>
   </odin:tabCont> 
   
   <odin:tabCont itemIndex="tab8" className="">
   	<table><tr><td><div id="gridDiv_grid10"></div></td></tr></table>
   </odin:tabCont>
   <odin:tabCont itemIndex="tab9" className="">
   	<table><tr><td><div id="gridDiv_grid11"></div></td></tr></table>
   </odin:tabCont>
   
</odin:tab>	

<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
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
	          <odin:gridDataCol name="eac114" />  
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
	    <odin:gridColumn  header="工伤参保日期"  width="120" dataIndex="eac114"     edited="false" />  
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
<odin:gridSelectColJs name="eae020" codeType="eae020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka030" codeType="AKA030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130" ></odin:gridSelectColJs>		
<odin:gridSelectColJs name="aka077" codeType="AKA077" ></odin:gridSelectColJs>			
<odin:gridSelectColJs name="akb022" codeType="AKB022" ></odin:gridSelectColJs>	
<odin:gridSelectColJs name="ake013" codeType="AKE013" ></odin:gridSelectColJs>	
	<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出报销记录(新)" handler="expPersonInfonew"   ></odin:buttonForToolBar> 				
		<odin:separator />
		<odin:buttonForToolBar text="导出报销记录EXCEL" handler="expPersonInfo"   ></odin:buttonForToolBar> 				
		<odin:separator />
		<odin:buttonForToolBar text="导出报销明细EXCEL" handler="expMyExcelMX" tooltip="导出全部明细EXCEL"  isLast="true"  ></odin:buttonForToolBar>
	</odin:toolBar>				
<odin:gridWithPagingTool property="kc25" applyTo="gridDiv_grid7" topToolBar="myToolBar1" autoFill="false" title="人员医疗保险待遇支付台账信息" pageSize="200" 
      url="/common/pageQueryAction.do?method=query" width="785" height="400" isFirstLoadData="true" forceNoScroll="false">
<odin:gridJsonDataModel>
<odin:gridDataCol name="costlist" />
  <odin:gridDataCol name="ectoken"/>
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="akb020" />
  <odin:gridDataCol name="gaa001" />
  <odin:gridDataCol name="gad001" />
  <odin:gridDataCol name="aka030" />
  <odin:gridDataCol name="aka130" />
  <odin:gridDataCol name="gah001" />
  <odin:gridDataCol name="gag002" />
  <odin:gridDataCol name="aaz216" />
  <odin:gridDataCol name="akc194"/> 
  <odin:gridDataCol name="aae030" /> 
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="ekc005" />
  <odin:gridDataCol name="akc264" /> 
  <odin:gridDataCol name="elc007" />
  <odin:gridDataCol name="ekb065" />
  <odin:gridDataCol name="ekb066" />
  <odin:gridDataCol name="akb067" /> 
  <odin:gridDataCol name="ake038" />
  <odin:gridDataCol name="ake039" />
  <odin:gridDataCol name="ake029" /> 
  <odin:gridDataCol name="eke133" /> 
  <odin:gridDataCol name="ake035" />
  <odin:gridDataCol name="ake034" />
  <odin:gridDataCol name="ake036" />
  
  <odin:gridDataCol name="ake046" />
  
  <odin:gridDataCol name="ake026" />
  <odin:gridDataCol name="eke024" />
  <odin:gridDataCol name="sbzf" />
  <odin:gridDataCol name="ake043" />
  <odin:gridDataCol name="ake032" />
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="aae283" />
  <odin:gridDataCol name="aka077" />
  <odin:gridDataCol name="akb022" />
  <odin:gridDataCol name="eke134" />
  <odin:gridDataCol name="eke048" />
  <odin:gridDataCol name="eke046" />
  <odin:gridDataCol name="eke045" />
  <odin:gridDataCol name="dbbx" />
  <odin:gridDataCol name="bcdb" />
  <odin:gridDataCol name="aaz216a" />
  <odin:gridDataCol name="ake013" />
  <odin:gridDataCol name="feiyong"/>
  <odin:gridDataCol name="aaz285" />
  <odin:gridDataCol name="ake060" />
  <odin:gridDataCol name="eke050" />
  <odin:gridDataCol name="ake069"  />
  <odin:gridDataCol name="aae013" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header=" " width="20" dataIndex="aka077"  codeType="AKA077" editor="select" edited="false"/>
  <odin:gridColumn  header="结算渠道" width="60" dataIndex="ectoken"  />  
  <odin:gridColumn  header="费用明细" width="60" dataIndex="aaz216" renderer="openToStop" />   
  <odin:gridColumn  header="险种类型" width="60" dataIndex="eae020"  codeType="EAE020" editor="select"/>
  <odin:gridColumn  header="结算单" width="50" dataIndex="costlist" renderer="costList" /> 
  <odin:gridColumn  header="就诊医院" width="100" dataIndex="aae044" />
  <odin:gridColumn  header="医院编码" width="80" dataIndex="akb020"  />
  <odin:gridColumn  header="医院国家编码" width="80" dataIndex="gaa001"  />
  <odin:gridColumn  header="医师国家编码" width="80" dataIndex="gad001"  />
  <odin:gridColumn  header="结算类型" width="70" dataIndex="aka030" editor="select"  codeType="AKA030" edited="false"/>
  <odin:gridColumn  header="报销类型" width="80" dataIndex="aka130"  codeType="AKA130" editor="select" edited="false"/>
  <odin:gridColumn  header="门诊慢特病国家编码" width="110" dataIndex="gah001" />
  <odin:gridColumn  header="日间手术疾病编码" width="110" dataIndex="gag002" />
  <odin:gridColumn  header="疾病名称" width="90" dataIndex="ekc005" />
  <odin:gridColumn  header="交易号" width="110" dataIndex="aaz216" hidden="true"/>
  <odin:gridColumn  header="结算时间" dataIndex="akc194" width="140"  />
  <odin:gridColumn  header="开始时间" width="80" dataIndex="aae030" />
  <odin:gridColumn  header="终止时间" width="80" dataIndex="aae031" />
  <odin:gridColumn  header="总费用" width="80" dataIndex="akc264" />
  <odin:gridColumn  header="当年账户" width="80" dataIndex="ake034"   />
  <odin:gridColumn  header="历年账户" width="80" dataIndex="ake036"   />
  
  <odin:gridColumn  header="共济账户" width="80" dataIndex="ake046"   />
  
  <odin:gridColumn  header="个人账户支出" width="80" dataIndex="ake038"  hidden="true" />
  <odin:gridColumn  header="统筹基金" width="80" dataIndex="ake039" />
  <odin:gridColumn  header="公务员补助" width="90" dataIndex="ake035" />
  <odin:gridColumn  header="单位补助" width="80" dataIndex="ake026" /> 
  <odin:gridColumn  header="二乙基金" width="80" dataIndex="ake032"/> 
  <odin:gridColumn  header="劳模基金" width="80" dataIndex="eke024" />
  <odin:gridColumn  header="离休基金" width="80" dataIndex="ake043" />
  <odin:gridColumn  header="残保基金" width="80" dataIndex="eke048" />
  <odin:gridColumn  header="优抚基金" width="80" dataIndex="eke046" />
  <odin:gridColumn  header="民政救助" width="80" dataIndex="eke045" />
  <odin:gridColumn  header="补充支付" width="70" dataIndex="ake029" />
  <odin:gridColumn  header="大病保险" width="80" dataIndex="dbbx" />
  <odin:gridColumn  header="普通大病保险" width="80" dataIndex="eke133" />
  <odin:gridColumn  header="备案大病保险" width="80" dataIndex="eke134" />
  <odin:gridColumn  header="自负现金" width="80" dataIndex="ekb065" />
  <odin:gridColumn  header="自费现金" width="80" dataIndex="ekb066"  /> 
  <odin:gridColumn  header="现金支付" width="110" dataIndex="akb067" />   
  <odin:gridColumn  header="社保支付" width="70" dataIndex="sbzf" />
  <odin:gridColumn  header="补充大病" width="70" dataIndex="bcdb" />
  <odin:gridColumn  header="罕见病救助金额" width="90" dataIndex="ake060" />
  <odin:gridColumn  header="工会互助" width="80" dataIndex="eke050" />
  <odin:gridColumn  header="大病无忧" width="80" dataIndex="ake069" />
  <odin:gridColumn  header="合计报销金额" width="100" hidden="false" dataIndex="elc007" />
  <odin:gridColumn  header="报销原因" width="80" dataIndex="ake013"  codeType="AKE013" editor="select" edited="false"/>
  <odin:gridColumn  header="结算流水号" width="80" dataIndex="aaz216a" edited="true" editor="text" renderer="copyAaz216"/>
  <odin:gridColumn  header="结算次序号" width="80" dataIndex="aae283" hidden="true"/>
  <odin:gridColumn  header="机构类型" width="60" dataIndex="akb022" editor="select"  codeType="AKB022" edited="false"/>
  <odin:gridColumn  header="原结算流水号" width="80" dataIndex="aaz285" edited="true" editor="text" renderer="copyAaz285"  />
  <odin:gridColumn  header="备注" width="180" dataIndex="aae013" edited="true" editor="text"    isLast="true"/>
  
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>
<odin:gridSelectColJs name="eac055" codeType="eac055" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac054" codeType="eac054" ></odin:gridSelectColJs>
 
<odin:editgrid property="ac90"   topBarId="myToolBar1"  applyTo="gridDiv_grid9"      title="卡信息"   width="768" height="350"    autoFill="false"  pageSize="20" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
	
 
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
	    
	    <odin:gridDataCol name="eac055"/>
	     <odin:gridDataCol name="eac051"/>
	      
		
	   <odin:gridDataCol name="eac054" isLast="true" />
        </odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		 
		    
		 
		  <odin:gridColumn  header="卡类型" dataIndex="eac055"  editor="select"  codeType="eac055"   width="80"/>
		  <odin:gridColumn  header="卡号" dataIndex="eac051"  width="255"    />
		  <odin:gridColumn  header="卡状态" dataIndex="eac054"  editor="select"  codeType="eac054"   width="100"  isLast="true" />

		</odin:gridColumnModel>	
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>		
	</odin:editgrid> 
<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz025" codeType="EAZ025" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz026" codeType="EAZ026" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae016" codeType="AAE016" ></odin:gridSelectColJs>
<odin:editgrid property="kc53" applyTo="gridDiv_grid8" title="医保黑名单信息" autoFill="false"  width="1000" height="450" forceNoScroll="false">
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
  <odin:gridDataCol name="aae016" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="医保险种" width="100" dataIndex="eae020" editor="select"  codeType="EAE020" edited="false" />
  <odin:gridColumn  header="人员黑名单类型" width="100" dataIndex="eaz025" editor="select"  codeType="EAZ025" edited="false" />
  <odin:gridColumn  header="开始时间" width="120" dataIndex="eaa033"/>
  <odin:gridColumn  header="结束时间" width="120" dataIndex="eaa034"/>
  <odin:gridColumn  header="人员黑名单状态" width="100" dataIndex="eaz026" editor="select"  codeType="EAZ026" edited="false" />
  <odin:gridColumn  header="经办人" width="70" dataIndex="aae011" />
  <odin:gridColumn  header="经办时间" width="120" dataIndex="aae036" />
  <odin:gridColumn  header="复核人" width="80" dataIndex="aae014" />
  <odin:gridColumn  header="复核时间" width="80" dataIndex="aae015" />
  <odin:gridColumn  header="复核标志" width="80" dataIndex="aae016" editor="select"  codeType="AAE016" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="ab01" applyTo="gridDiv_grid10" title="单位信息" width="780" height="350" autoFill="false" >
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

<odin:gridWithPagingTool property="kc92" applyTo="gridDiv_grid11" topToolBar="myToolBar1" autoFill="false" title="大病无忧参保信息" pageSize="200" 
      url="/common/pageQueryAction.do?method=query" width="780" height="500" isFirstLoadData="true" forceNoScroll="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aae140"/>
  <odin:gridDataCol name="aae030"/>
  <odin:gridDataCol name="aae031"/>
  <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="险种类型" dataIndex="aae140" width="120" edited="false" hidden="false"/>
  <odin:gridColumn  header="待遇开始时间" dataIndex="aae030" width="120" edited="false" />
  <odin:gridColumn  header="待遇结束时间" dataIndex="aae031" width="120" edited="false"/>
  <odin:gridColumn  header="备注" dataIndex="aae013" width="120" edited="false" editor="text" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>

 
</odin:base>
<script>
	Ext.onReady(function(){
	
	 var date =SysParam.sysdate	;
	     document.all.ake010end.value=date.format('Y-m-d')	; 
		 document.all.ake010beg.value=date.format('Y')+"-01-01"	;
	    Ext.getCmp('mygroupBox2').show();
	    Ext.getCmp('mygroupBox1').show();
	    
	});
    function qingKong()
			  {
			      odin.reset();     
			  }
</script>
</body>
</html>
<tags:SysCalControl/>
<tags:SysParam/>

