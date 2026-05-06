<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.insigma.siis.local.business.systembillmgmt.bs.*"%>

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
<script type="text/javascript" src="ModuleRefer.js"></script>
<script type="text/javascript" src="problemReferStub.js"></script>
<script type="text/javascript" src="getBillInfoByModuleidStub.js"></script>
<script type="text/javascript" src="sectionOfficeAuditingStub.js"></script>
<script type="text/javascript" src="guidanceAuditingStub.js"></script>
<script type="text/javascript" src="moduleUpdateStub.js"></script>
<script type="text/javascript" src="xxTestStub.js"></script>
<script type="text/javascript" src="ksTestStub.js"></script>
<script type="text/javascript" src="billStateControlStub.js"></script>

<script type="text/javascript" src="personStateControlStub.js"></script>
<script type="text/javascript" src="reguidanceAuditingStub.js"></script>
<script type="text/javascript" src="confirmStub.js"></script>
<script type="text/javascript" src="personGuidanceAuditingStub.js"></script>
<script type="text/javascript" src="personUpdateStub.js"></script>
<script type="text/javascript" src="personReferStub.js"></script>
<script type="text/javascript" src="PersonRefer.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>


<script type="text/javascript" src="orgRefer.js"></script>
<script type="text/javascript" src="orgReferStub.js"></script>
<script type="text/javascript" src="orgSectionOfficeAuditingStub.js"></script>
<script type="text/javascript" src="getOrgBillInfoByModuleidStub.js"></script>
<script type="text/javascript" src="getOrgInfoStub.js"></script>
<script type="text/javascript" src="orgGuidanceAuditingStub.js"></script>
<script type="text/javascript" src="orgxgStub.js"></script>
<script type="text/javascript" src="orgXxTestStub.js"></script>
<script type="text/javascript" src="orgBillStateControlStub.js"></script>



<body>
<odin:base>
<script type="text/javascript" src="BillRefer.js"></script>
        <table align="center">
 		    <odin:select property="billstyle" codeType="BILLSTYLE" onchange="changeBillStyle" value='1' label="单子类型" /> 
 		</table> 
        <table align="right">
             <tr>
               <td align="left" style=" border-bottom:#94999c 1px dashed;">
                 <%
                   BillReferBS bs=new BillReferBS();
                 %>
                  <a href="" style="text-decoration: none" target="_blank" title="序号"><font size="2">序号: <%=bs.getBillXh() %></font></a>
               </td>
             </tr>
 		</table> 
        <br>	
        <div id="moudle" style="display='';">            
  		<table width="100%" border="0" bgcolor="#99CCFF">
		    <tr bgcolor="#ffffff">
		      <td width="20%"><font size="2">模块名称</font></td>
		      <td colspan="3"><table><tr><odin:textEdit property="mkmc" colspan="1"  size="126"/></tr></table></td>
	        </tr> 
		    <tr bgcolor="#ffffff">
		      <td width="20%"><font size="2">业务科室</font></td>
              <odin:select property="ywks" data="['1','参保登记登记科'],['2','财务科'],['3','审核科'],['4','办公室'],['5','待遇支付科'],
              ['6','稽核科'],['7','被征地科']" colspan="1" size="45" width="392"/>
		      <td width="280"><table><tr><odin:textEdit property="lxdh" label="联系电话"/></tr></table></td>
		      <td width="194">&nbsp;</td>
		    </tr>
		    <tr bgcolor="#ffffff">
		      <td rowspan="3" width="20%"><font size="2"><label id="label1" ></label></font></td>
		      <td height="97" colspan="3"><textarea name="wtms" cols="90" rows="6"></textarea></td>
		    </tr>
		    
		    <tr bgcolor="#ffffff">
		      <td height="13" ><table><tr><td><div id="button1" ><odin:button text="&nbsp;提交&nbsp;"  handler="refer"/></div></td></tr></table></td>
		      <td height="13"><table><tr><odin:select property="kstjr" label="&nbsp;&nbsp;&nbsp;&nbsp;提交人：" codeType="AAE011" maxHeight="180" width="140" /></tr></table></td>
		      <td height="13"><table><tr><odin:dateEdit  property="kstjsj" label="时间" colspan="2"  size="14"/></tr></table></td>
		    </tr>
		    <tr bgcolor="#ffffff">
		      <td height="14">
		        <table> 
		          <tr>
		             <td><div id="button2" style="display: none;"><odin:button text="&nbsp;审核&nbsp;"  handler="audit"/></div></td>    
		             <td align="right"><div id="button3" style="display: none;"><input type="checkbox" name="xiugai"  onclick="update(this)"/><font size="2">修改</font></div></td>
		          </tr>
		        </table>
		      </td>
		      <td height="14"><table><tr><odin:select property="ksfzr" label="科室负责人：" codeType="AAE011"  maxHeight="180" width="140" /></tr></table></td>
		      <td height="14"><table><tr><odin:dateEdit  property="ksfzrtjsj" label="时间" colspan="2"  size="14"/></tr></table></td>
		    </tr>
		    
		    <tr  bgcolor="#ffffff">
		      <td rowspan="2" width="20%"><font size="2"><label id="label2" ></label></font></td>
		      <td height="43" colspan="3"><textarea name="dwldyj" cols="90" rows="3"></textarea></td>
	        </tr>
		    <tr bgcolor="#ffffff">
		      <td><table><tr><td><div id="button4" style="display: none;"><odin:button text="&nbsp;审核&nbsp;"  handler="ldaudit"/></div></td><odin:hidden  property="moduleid" /></tr></table></td>
		      <td><table><tr><odin:select property="dwld" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;领导：" codeType="AAE011"  maxHeight="180" width="140" /></tr></table></td>
		      <td><table><tr><odin:dateEdit  property="dwldtjsj" label="时间" colspan="2"  size="14"/></tr></table></td>
		    </tr>
		    <tr bgcolor="#ffffff">
		      <td rowspan="2" width="20%"><font size="2"><label id="label3" ></label></font></td>
		      <td height="41" colspan="3"><textarea name="xgsm" cols="90" rows="3"></textarea></td>
	        </tr>
		    
		    <tr bgcolor="#ffffff">
		      <td><table><tr><td><div id="button5" style="display: none;"><odin:button text="&nbsp;修改&nbsp;"  handler="mkupdate"/></div></td></tr></table></td>
		      <td><table><tr><odin:textEdit property="mkxgr" label="&nbsp;&nbsp;&nbsp;&nbsp;修改人："  width="140" /></tr></table></td>
		      <td><table><tr><odin:dateEdit  property="mkxgrtjsj" label="时间" colspan="2"  size="14"/></tr></table></td>
		    </tr>	
		    
		    <tr bgcolor="#ffffff">
		      <td rowspan="2" width="20%"><font size="2"><label id="label4" ></label></font></td>
		      <td height="40" colspan="3"><textarea name="xxrycsyj" cols="90" rows="3"></textarea></td>
	        </tr>
			<tr bgcolor="#ffffff">
		      <td><table><tr><td><div id="button6" style="display: none;"><odin:button text="测试成功"  handler="xxaudit"/></div></td></tr></table></td>
		      <td><table><tr><odin:textEdit property="xxcsr" label="&nbsp;&nbsp;&nbsp;&nbsp;测试人："  width="140" /></tr></table></td>
		      <td><table><tr><odin:dateEdit  property="xxcsrtjsj" label="时间" colspan="2"  size="14"/></tr></table></td>
		    </tr>	
			<tr bgcolor="#ffffff">
		      <td rowspan="2" width="20%"><font size="2"><label id="label5" ></label></font></td>
		      <td height="40" colspan="3"><textarea name="kscsyj" cols="90" rows="3"></textarea></td>
	        </tr>	
			<tr bgcolor="#ffffff">
		      <td><table><tr><td><div id="button7" style="display: none;"><odin:button text="测试成功"  handler="ksaudit"/></div></td>
		          <td><input type="checkbox" id="chexiao" name="chexiao"  onclick="chexiao(this)"/><font size="2">单子撤销(选中撤销)</font></td></tr></table></td>
		      <td><table><tr><odin:textEdit property="kscsr" label="&nbsp;&nbsp;&nbsp;&nbsp;测试人："  width="140" /></tr></table></td>
		      <td><table><tr><odin:dateEdit  property="kscsrtjsj" label="时间" colspan="2"  size="14"/></tr></table></td>
		    </tr>				    			
		  </table>
          </div>
          <div id="personData" style="display='none';">
			<table width="100%" border="0" bgcolor="#99CCFF">
			  <tr bgcolor="#ffffff" height="29">
			    <td width="16%" rowspan="2"><font size="2">修改险种</font></td>
			    <td width="21%"><input type="checkbox" name="old_p" /><font size="2">养老</font></td>
			    <td width="21%"><input type="checkbox" name="medica_p" /><font size="2">医疗</font></td>
			    <td width="21%"><input type="checkbox" name="injury_p" /><font size="2">工伤</font></td>
			    <td width="21%"><input type="checkbox" name="unemploy_p" /><font size="2">失业</font></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
			    <td><input type="checkbox" name="procreate_p" /><font size="2">生育</font></td>
			    <td><input type="checkbox" name="landless_p" /><font size="2">被征地</font></td>
			    <td><input type="checkbox" name="town_p" /><font size="2">城乡</font></td>
			    <td><input type="checkbox" name="landtrade_p" /><font size="2">土地流转</font></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
			    <td><font size="2">修改类型</font></td>
			    <td colspan="4">
			      	<table width="100%" border="0"  bgcolor="#99CCFF">
			          <tr bgcolor="#ffffff" height="29">
			            <td width="20%"><input type="checkbox" name="xmxg_p" /><font size="2">姓名</font></td>
			            <td width="20%"><input type="checkbox" name="sfzxg_p" /><font size="2">身份证修改</font></td>
			            <td width="20%"><input type="checkbox" name="cjgzrqxg_p" /><font size="2">参加工作时间</font></td>
			            <td width="20%"><input type="checkbox" name="gryssjhx_p" /><font size="2">个人应收数据核销</font></td>
			            <td width="20%"><input type="checkbox" name="qt_p" /><font size="2">其它</font></td>
			          </tr>
			        </table>
                </td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29"> 
			    <td width="16%"><font size="2">业务科室</font></td>
			    <odin:select property="ywksp" data="['1','参保登记登记科'],['2','财务科'],['3','审核科'],['4','办公室'],['5','待遇支付科'],
              ['6','稽核科'],['7','被征地科']" colspan="1"  width="140"/>
			    <td width="20%">&nbsp;</td>
			    <td width="20%">&nbsp;</td>
			    <td width="20%">&nbsp;</td>
			  </tr>      
			  <tr bgcolor="#ffffff" height="29">
			    <td rowspan="4"><font size="2">原数据</font></td>
			    <td colspan="2"><table><tr><odin:textEdit property="sch_p" label="&nbsp;&nbsp;手册号:(手工输入)" onchange="getPInfo(this)"  /></tr></table></td>
			    <td colspan="2"><table><tr><odin:textEdit property="xm_p" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;姓名:(取系统数据)" disabled="true" /></tr></table></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
			    <td colspan="2"><table><tr><odin:textEdit property="sfz_p" label="身份证:(取系统数据)" disabled="true" /></tr></table></td>
			    <td colspan="2"><table><tr><odin:textEdit property="cjgzsj_p" label="参加工作时间:(取系统数据)"  disabled="true" /></tr></table></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
		        <td colspan="4"><textarea name="xgyy_p" cols='91' onfocus="changeXgyy()" rows="3">需修改的原因（手工输入）</textarea></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
                <td colspan="4"><textarea name="clqd_p" cols="91" onfocus="changeClqd()" rows="2">附材料清单</textarea></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
			    <td rowspan="4"><font size="2">修改后数据</font></td>
			    <td colspan="2"><table><tr><odin:textEdit property="xmxgh_p" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;姓名:(手工输入)"   /></tr></table></td>
			    <td colspan="2"><table><tr><odin:textEdit property="sfzxgh_p" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			    &nbsp;身份证:(手工输入)"  onblur="checkIdCard()" /></tr></table></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
			  	<td colspan="2">&nbsp;</td>
			    <td colspan="2"><table><tr><odin:textEdit property="cjgzsjxgh_p" label="&nbsp;&nbsp;参加工作时间:(手工输入)"   /></tr></table></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
			    <td colspan="2"><table><tr><td><div id="p1" ><odin:button text="&nbsp;提交&nbsp;"  handler="refer_p"/></div></td></tr></table></td>
		        <td><table><tr><odin:select property="kstjrp" label="&nbsp;&nbsp;&nbsp;&nbsp;提交人:" codeType="AAE011" maxHeight="180" width="66" /></tr></table></td>
		        <td><table><tr><odin:dateEdit  property="kstjsj_p" label="时间:" colspan="2"  size="14"/></tr></table></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
                <td colspan="2"><table><tr><td><div id="p2" style="display: none;" ><odin:button text="&nbsp;审核&nbsp;"  handler="refer_p2"/></div></td><td><div id="p3" style="display: none;"><odin:checkbox label="修改" value="edit_p2" property="dw_edit" onclick="edit_p2()"/></div></td></tr></table></td>
		        <td><table><tr><odin:select property="ksfzrp" label="科室负责人:" codeType="AAE011"  maxHeight="180" width="66" /></tr></table></td>
		        <td><table><tr><odin:dateEdit  property="ksfzrtjsjp" label="时间:" colspan="2"  size="14"/></tr></table></td>
			  </tr>			  
			  <tr bgcolor="#ffffff" height="29">
			    <td rowspan="2"><font size="2">单位领导意见</font></td>
			    <td colspan="4"><textarea name="dwldyj_p" cols="91" rows="2" onfocus="clear_dwldyj_p()">单位领导意见</textarea></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
			    <td colspan="2"><table><tr><td><div id="p4" style="display: none;" ><odin:button text="&nbsp;审核&nbsp;"  handler="refer_p4"/></div></td></tr></table></td>
		        <td><table><tr><odin:select property="dwldp" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;领导:" codeType="AAE011"  maxHeight="180" width="66" /></tr></table></td>
		        <td><table><tr><odin:dateEdit  property="dwldtjsj_p" label="时间:" colspan="2"  size="14"/></tr></table></td>
			  </tr>			  
			  <tr bgcolor="#ffffff" height="29">
			    <td rowspan="2"><font size="2">复核情况意见</font></td>
			    <td colspan="4"><textarea name="xgsm_p" cols="91" rows="2" onfocus="clear_xgsm_p()">复核意见</textarea></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
			    <td colspan="2"><table><tr><td><div id="p5" style="display: none;" ><odin:button text="&nbsp;复核&nbsp;"  handler="refer_p5"/></div></td></tr></table></td>
		        <td><table><tr><odin:textEdit property="mkxgr_p" label="&nbsp;&nbsp;&nbsp;&nbsp;修改人："  width="78" /></tr></table></td>
		        <td><table><tr><odin:dateEdit  property="mkxgrtjsj_p" label="时间:" colspan="2"  size="14"/></tr></table></td>
			  </tr>					  
			  <tr bgcolor="#ffffff" height="29">
			    <td rowspan="2"><font size="2">审核情况</font></td>
			    <td colspan="4"><textarea name="xxrycsyj_p" cols="91" rows="2" onfocus="clear_xxrycsyj_p()">信息人员测试意见</textarea></td>
			  </tr>  
			  <tr bgcolor="#ffffff" height="29">
			    <td colspan="2"><table><tr><td><div id="p6" style="display: none;" ><odin:button text="&nbsp;测试成功&nbsp;"  handler="refer_p6"/></div></td><td><odin:checkbox property="drop_person" label="单子撤销" onclick="drop_p()"></odin:checkbox></td></tr></table></td>
		        <td><table><tr><odin:textEdit property="xxcsr_p" label="&nbsp;&nbsp;&nbsp;&nbsp;审核人："  width="78" /></tr></table></td>
		        <td><table><tr><odin:dateEdit  property="xxcsrtjsj_p" label="时间:" colspan="2"  size="14"/></tr></table></td>
			  </tr>	    
			</table>
          </div>
           <div id="orgData" style="display='none';">
			<table width="100%" border="0" bgcolor="#99CCFF">
			  <tr bgcolor="#ffffff" height="29">
			    <td width="16%" rowspan="2"><font size="2">修改险种</font></td>
			    <td width="21%"><input type="checkbox" name="old_o" /><font size="2">养老</font></td>
			    <td width="21%"><input type="checkbox" name="medica_o" /><font size="2">医疗</font></td>
			    <td width="21%"><input type="checkbox" name="injury_o" /><font size="2">工伤</font></td>
			    <td width="21%"><input type="checkbox" name="unemploy_o" /><font size="2">失业</font></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
			    <td><input type="checkbox" name="procreate_o" /><font size="2">生育</font></td>
			    <td><input type="checkbox" name="landless_o" /><font size="2">被征地</font></td>
			    <td><input type="checkbox" name="town_o" /><font size="2">城乡</font></td>
			    <td><input type="checkbox" name="landtrade_o" /><font size="2">土地流转</font></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
			    <td><font size="2">修改类型</font></td>
			    <td colspan="4">
			      	<table width="100%" border="0"  bgcolor="#99CCFF">
			          <tr bgcolor="#ffffff" height="29">
			            <td width="40%"><input type="checkbox" name="dwsjhx_o" /><font size="2">单位应收(实到)数据核销</font></td>
			            <td width="30%"><input type="checkbox" name="dwjftz_o" /><font size="2">单位缴费调整</font></td>
			            <td width="30%"><input type="checkbox" name="qt_o" /><font size="2">其他</font></td>
			          </tr>
			        </table>
                </td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29"> 
			    <td width="16%"><font size="2">业务科室</font></td>
			    <odin:select property="ywks_o" data="['1','参保登记登记科'],['2','财务科'],['3','审核科'],['4','办公室'],['5','待遇支付科'],
              ['6','稽核科'],['7','被征地科']" colspan="1"  width="140"/>
			    <td width="20%">&nbsp;</td>
			    <td width="20%">&nbsp;</td>
			    <td width="20%">&nbsp;</td>
			  </tr>      
			  <tr bgcolor="#ffffff" height="29">
			    <td rowspan="5"><font size="2">数据修改说明</font></td>
			    <td colspan="2"><table><tr><odin:textEdit property="dwbm_o" label="&nbsp;&nbsp;单位编码:(手工输入)" onblur="getOrgInfo1()"  /></tr></table></td>
			    <td colspan="2"><table><tr><odin:textEdit property="dwmc_o" label="单位名称:(取系统数据)"  readonly="true"/></tr></table></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
		        <td colspan="4"><textarea name="xgyy_o" cols='91' rows="3" onfocus="javascript:this.value='';">需修改的原因（手工输入）</textarea></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
                <td colspan="4"><textarea name="clqd_o" cols="91" rows="2" onfocus="javascript:this.value='';">附材料清单</textarea></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
			    <td colspan="2"><table><tr><td> <div id="button1_o"> <odin:button handler="referOrg" text="提交"></odin:button></div></td></tr></table> </td> 
		        <td><table><tr><odin:select property="kstjr_o" label="&nbsp;&nbsp;&nbsp;&nbsp;提交人:" codeType="AAE011" maxHeight="180" width="66" /></tr></table></td>
		        <td><table><tr><odin:dateEdit  property="kstjsj_o" label="时间:" colspan="2"  size="14"/></tr></table></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
                <td colspan="2"><table><tr><td> <div id="button2_o" style="display: none;"> <odin:button handler="ksfzrAudit" text="提交"/> </div></td>
                	 <td><div id="xiugai_o" style="display:none;"><input type="checkbox" name="xiugai3"  onclick="update3(this)"/><font size="2">修改</font></div></td></tr></table> </td>
		        <td><table><tr><odin:select property="ksfzr_o" label="科室负责人:" codeType="AAE011"  maxHeight="180" width="66" /></tr></table></td>
		        <td><table><tr><odin:dateEdit  property="ksfzrtjsj_o" label="时间:" colspan="2"  size="14"/></tr></table></td>
			  </tr>				  
			  <tr bgcolor="#ffffff" height="29">
			    <td rowspan="2"><font size="2">单位领导意见</font></td>
			    <td colspan="4"><textarea name="dwldyj_o" cols="91" rows="2" onfocus="javascript:this.value='';">单位领导意见</textarea></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
			    <td colspan="2"><table><tr><td> <div id="button3_o" style="display: none"> <odin:button handler="orgldaudit" text="审核"></odin:button></div></td></tr></table> </td>
		        <td><table><tr><odin:select property="dwld_o" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;领导:" codeType="AAE011"  maxHeight="180" width="66" /></tr></table></td>
		        <td><table><tr><odin:dateEdit  property="dwldtjsj_o" label="时间:" colspan="2"  size="14"/></tr></table></td>
			  </tr>	
			  <tr bgcolor="#ffffff" height="29">
			    <td rowspan="2"><font size="2">复核情况意见</font></td>
			    <td colspan="4"><textarea name="xgsm_o" cols="91" rows="2" onfocus="javascript:this.value='';">复核意见</textarea></td>
			  </tr>
			  <tr bgcolor="#ffffff" height="29">
			    <td colspan="2"><table><tr><td> <div id="button4_o" style="display: none"> <odin:button handler="orgXg" text="修改"></odin:button></div></td></tr></table> </td>
		        <td><table><tr><odin:textEdit property="mkxgr_o" label="&nbsp;&nbsp;&nbsp;&nbsp;修改人："  width="78" /></tr></table></td>
		        <td><table><tr><odin:dateEdit  property="mkxgrtjsj_o" label="时间:" colspan="2"  size="14"/></tr></table></td>
			  </tr>					  
			  <tr bgcolor="#ffffff" height="29">
			    <td rowspan="2"><font size="2">审核情况</font></td>
			    <td colspan="4"><textarea name="xxrycsyj_o" cols="91" rows="2" onfocus="javascript:this.value='';">信息测试人员</textarea></td>
			  </tr>  
			  <tr bgcolor="#ffffff" height="29">
			   <td colspan="2"><table><tr><td> <div id="button5_o" style="display: none"> <odin:button handler="orgXxaudit" text="审核"></odin:button></div></td>
			   <td><input type="checkbox" id="chexiao3" name="chexiao3"  onclick="chexiao3(this)"/><font size="2">单子撤销(选中撤销)</font></td>
			   </tr></table> </td>
		        <td><table><tr><odin:textEdit property="xxcsr_o" label="&nbsp;&nbsp;&nbsp;&nbsp;审核人："  width="78" /></tr></table></td>
		        <td><table><tr><odin:dateEdit  property="xxcsrtjsj_o" label="时间:" colspan="2"  size="14"/></tr></table></td>
			  </tr>	    
			</table>
          </div>
</odin:base>

<script>
	Ext.onReady(function(){
        var time=SysParam.sysdate;
        document.all.kstjsj.value=time.format('Y-m-d');
        document.all.ksfzrtjsj.value=time.format('Y-m-d');
        document.all.dwldtjsj.value=time.format('Y-m-d');
        document.all.mkxgrtjsj.value=time.format('Y-m-d');
        document.all.xxcsrtjsj.value=time.format('Y-m-d');
        document.all.kscsrtjsj.value=time.format('Y-m-d');
	   
	    document.getElementById("label1").innerText="问题描述(可以编辑)"; 
	    document.getElementById("label2").innerText="单位领导意见";
        document.getElementById("label3").innerText="修改说明";
        document.getElementById("label4").innerText="信息人员测试意见";
        document.getElementById("label5").innerText="科室测试意见";   	    
	    var moduleid='<%=request.getParameter("moduleid")%>';
	    var billstyle='<%=request.getParameter("billstyle")%>'
	    if(moduleid!=null&&moduleid!=""&&moduleid!="null" && billstyle=="1"){
	         document.all.moduleid.value=moduleid;
             getBillInfoByModuleid(moduleid,getBillInfoByModuleidSuccess,failfun,true,true);
        }
        if(moduleid!=null&&moduleid!=""&&moduleid!="null" && billstyle=="2"){
        	document.all.moduleid.value=moduleid;
        	getBillInfoByModuleid(moduleid,getPersonInfoByModuleidSuccess,failfun,true,true);
        }
        if(moduleid!=null&&moduleid!=""&&moduleid!="null" && billstyle=="3"){
        	document.all.billstyle.value=billstyle;
         	document.all.moduleid.value=moduleid;
         	getOrgBillInfoByModuleid(moduleid,getOrgBillInfoByModuleidSuccess,failfun,true,true);
        }
        
	});
</script>
</body>
<tags:SysParam/>
</html>

