<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="OldAgeArchivesAlterEnterprise.js"></script>
<script type="text/javascript" src="retrieveOldAgeArchiveStub.js"></script>
<script type="text/javascript" src="searchaae010Stub.js"></script>
<script type="text/javascript" src="query0Stub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>事业档案变更</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br><table><tr><td height="8"></td></tr></table> 
<tags:BasicEmpInfo  onPersonSelected="retrieveOldAgeArchiveInfo"/>  
   
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/ArchivesAlterEnterprise/SaveAction.do?method=save" method="post">


<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<table width="98%" align="center" >  
<tr>
	<td>
	   <odin:groupBox title="支付信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   		<tr>
		   			<odin:select property="YHLX" codeType="YHLX" label="&nbsp&nbsp&nbsp发放银行选择" value="1003" data="['1001','社会保障卡银行帐户'],['1002','市民卡绑定银行帐户'],['1003','自定义帐户']" onchange="getYHLX()" />
		   		</tr>
				<tr>
				 	<odin:select property="aae008" codeType="aae008" label="委托发放银行" size="24" filter=" aaa102 in (1000,2020,3000,4000,5000,7000,'9300')"/>
			   	 	<odin:textEdit property="aae010" label="银行账号"   onchange="findaae010(this)"/>
			   	 	<odin:textEdit property="eaz049" label="异地开户银行"/>
			   	</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>    
<tr>
	<td>
	   <odin:groupBox title="关键信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   		<tr>
		   			<td colspan="4">
						<table cellpadding="0" cellspacing="0" width="">
							<tr>
								<odin:textIconEdit property="aab001" label="&nbsp&nbsp&nbsp单位编码" readonly="true" size="23" />
								<odin:textEdit property="aab004" label="" readonly="true" size="43" />
							</tr>
						</table>
					</td>
			   	 	<odin:dateEdit property="aic334s" label="档案记载出生年月" onchange="aic334sDate(this)"/> 
			   	</tr>
				<tr>
			    	<odin:select property="aic161" codeType="aic161" label="离退休类别" required="true"/>
			     	<odin:dateEdit property="aic162" label="离退休日期" required="true" onchange="aic162Date(this)"/>
			     	<odin:dateEdit property="eae007" label="享受开始年月" required="true" format="Ym"/>
			   </tr>
				<tr>
   					<td colspan="2"><table><tr>
	   				<odin:hidden property="eic022"/>	
	   				<odin:textEdit property="eic022y" label="&nbsp累积缴费年限" width="58" />
	   				<odin:textEdit property="eic022m" label="&nbsp年" width="50"/><td style="font:12px">月</td>
	   				</tr></table></td>
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="aae200" />
	   				<odin:textEdit property="aae200y" label="视同缴费年限" width="60"/>
	   				<odin:textEdit property="aae200m" label="&nbsp年" width="50"/><td style="font:12px">月</td>
	   				</tr></table></td>   				 
	   				<odin:hidden property="aae201" />
	   				<td colspan="2"><table><tr>
	   				<odin:textEdit property="aae201y" label="&nbsp&nbsp&nbsp&nbsp实际缴费年限"  width="60" />
	   				<odin:textEdit property="aae201m" label="&nbsp年"  width="50"/><td style="font:12px">月</td>
	   				</tr></table></td>
   				</tr>
   				
   	<!--				
			   	<tr>
   					<odin:select property="aaa152" label="军转级别" codeType="aaa152" size="23" />
   					<td colspan="2"><table><tr>
   					<odin:hidden property="aac022" />
   					<odin:textEdit property="aac022y" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp军龄" width="58" />
   					<odin:textEdit property="aac022m" label="&nbsp年" width="50" /><td style="font:12px">月</td>
   					</tr></table></td>
   					<td colspan="2"><table><tr>
   					<odin:hidden property="aae203" />
   					<odin:textEdit property="aae203y" label="&nbsp&nbsp&nbsp&nbsp军龄折算年限" width="65" />
   					<odin:textEdit property="aae203m" label="&nbsp年" width="50" /><td style="font:12px">月</td>
   					</tr></table></td>
   				</tr>
   				
   		--> 		
   				
     <!--	<tr>
   					<odin:select property="eic024" label="军转干部" codeType="eic024" size="23"/>
   					<odin:select property="eic025" label="53年前入伍" codeType="eic025" size="23"/>
   					<odin:select property="eic035" label="工商业者身份" codeType="eic035"  />
   				</tr>
     -->   
   				<tr>
	   				
			   		<td colspan="2" ><table><tr>
	   				<odin:hidden property="eic027"/>	
	   				<odin:textEdit property="eic027y" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp连续工龄" width="50"   required="true" />
	   				<odin:textEdit property="eic027m" label="&nbsp年" width="55"   /><td style="font:12px">月</td>
	   				</tr></table></td> 
			   		<odin:select property="aaa154" label="荣誉级别" codeType="aaa154" />
			   		<odin:dateEdit property="aac054s" label="荣誉时间"  onchange="aac054Date(this)" />
			   		
			   		
			<!--   		<odin:select property="eic036" label="53年前参加工作" codeType="eic036" />	--> 
   				</tr>
			   	<tr>
	   	 			<odin:select property="eic090" label="行政职务(级别)" codeType="EIC090" size="23"/>  
	     			<odin:select property="eic091" label="技术职称" codeType="EIC091" size="23"/>	     			
	     			<odin:select property="eic092" label="技术等级" codeType="EIC092"  size="23"/>
	  			</tr>
	  			<tr>
	  				<odin:select property="eic073" label="机关工勤人员" codeType="EIC073" size="23"/>
	  				<odin:select property="eic033" label="市属事业单位离休人员" codeType="EIC033" size="23"/>
	  				<odin:select property="eic037" label="事改企人员" codeType="EIC037" size="18" value="0" />
	  			</tr>
	  			<tr>
	  				<odin:select property="eic024" label="军转干部" codeType="eic024" size="23"/>
	  				<odin:select property="aaa152" label="军转级别" codeType="aaa152" size="23"/>
	  				<odin:select property="tda002" label="享受市级军转补贴" codeType="TDA002" size="23"/>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
	   <odin:groupBox title="非关键信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>		   
			   <tr> 
			   		<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" size="23" onchange="eab009Change"/>
			   		<odin:select property="eab030" label="所属社区" codeType="EAB030" size="23"/>
			   		<td></td><td></td>
			   </tr>
			   <tr>			   	 
			   		<odin:textEdit property="aae006" label="家庭地址" />
			   		<odin:textEdit property="aae007" label="邮政编码" />
			        <odin:textEdit property="aae005" label="联系电话" />			   	 		   	 		
			   </tr>
			   <tr>
			   	 	<odin:textEdit property="aae013" label="备注" colspan="5" size="86"/>
			   </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
		<div style="color:red;font-size:12">&nbsp; * 注意: 修改“关键信息”需取得相应权限！</div>
	</td>
</tr>

<tr>
<td>
<odin:groupBox>
<table width="98%" >
		<tr>
				
			<odin:textEdit property="eic021" label="修改原因"  colspan="6"  size="100"/>
				
		</tr>
</table>
</odin:groupBox>
</td>
</tr>

<odin:hidden property="aaa005"/>
<odin:hidden property="aaz001s"/>
<odin:hidden property="aab001s"/>
<odin:hidden property="aab004s"/>
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz001"/>




<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aac006"/><!-- 出生日期 -->
<odin:hidden property="aac004"/><!-- 性别 -->
<odin:hidden property="aac014"/>
<odin:hidden property="aac015"/>
<odin:hidden property="aac020"/>




</table>
</odin:form>
</odin:base>
</body>
</html>

