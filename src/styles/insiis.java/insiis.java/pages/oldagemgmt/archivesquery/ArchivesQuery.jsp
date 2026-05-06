<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>


<html>
<script type="text/javascript" src="retrieveArchivesStub.js"></script>
<script type="text/javascript" src="ArchivesQuery.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休综合查询</title> 
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<div>
<odin:tab id="tab" width="786" height="740"   tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="退休人员基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="待遇项目信息" id="tab4"></odin:tabItem>
       <odin:tabItem title="历史发放明细" id="tab2"></odin:tabItem>
       <odin:tabItem title="养老账户信息" id="tab3" ></odin:tabItem>
       <odin:tabItem title="变动记录" id="tab5"></odin:tabItem>
       <odin:tabItem title="其他支付记录" id="tab7"></odin:tabItem>
       <odin:tabItem title="终止记录" id="tab6" isLast="true"></odin:tabItem>
   </odin:tabModel>
   <odin:tabCont itemIndex="tab1" className="tab"          >
<tags:BasicEmpInfo  onPersonSelected="retriveInfo" />
   		<odin:groupBox title="待遇信息">
   			<table width="100%">	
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
	   				<odin:textEdit property="eic022y" label="&nbsp&nbsp&nbsp累计缴费年限" width="50" readonly="true"/>
	   				<odin:textEdit property="eic022m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="aae200" />
	   				<odin:textEdit property="aae200y" label="&nbsp&nbsp&nbsp&nbsp视同缴费年限" width="50" readonly="true"/>
	   				<odin:textEdit property="aae200m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>   				 
	   				<odin:hidden property="aae201" />
	   				<td colspan="2"><table><tr>
	   				<odin:textEdit property="aae201y" label="&nbsp&nbsp&nbsp实际缴费年限"  width="50" readonly="true"/>
	   				<odin:textEdit property="aae201m" label="&nbsp年"  width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
   				</tr>
   				<tr>
	   				<odin:select property="eic071" label="低保标志" codeType="eic071" size="20" readonly="true" />
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="eic016"/>	
	   				<odin:textEdit property="eic016y" label="&nbsp&nbsp&nbsp&nbsp低保缴费年限" width="50" readonly="true"/>
	   				<odin:textEdit property="eic016m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
	   				<odin:textEdit property="eic017" label="低保缴费系数" size="23" readonly="true" />
   				</tr>
   				<tr>
   					<odin:select property="aac019" label="特殊工种类型"  codeType="aac019" size="20" readonly="true"/>
   					<td colspan="2"><table><tr>
   					<odin:hidden property="eac065"/>
   					<odin:textEdit property="eac065y" label="&nbsp&nbsp&nbsp&nbsp特殊工种年限" width="50" readonly="true" />
   					<odin:textEdit property="eac065m" label="&nbsp年" width="50"  readonly="true" /><td style="font:12px">月</td>
   					</tr></table></td>
   					<td colspan="2"><table><tr>
	   				<odin:hidden property="aae204"/> 
	   				<odin:textEdit property="aae204y" label="特殊工种折算年限" width="50" readonly="true" /> 
	   				<odin:textEdit property="aae204m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td> 
	   				</tr></table></td>  					
   				</tr>
   				<tr>
   					<odin:select property="aaa152" label="军转级别" codeType="aaa152" size="20" readonly="true"/>
   					<td colspan="2"><table><tr>
   					<odin:hidden property="aac022" />
   					<odin:textEdit property="aac022y" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp军龄" width="50" readonly="true" />
   					<odin:textEdit property="aac022m" label="&nbsp年" width="50" readonly="true" /><td style="font:12px">月</td>
   					</tr></table></td>
   					<td colspan="2"><table><tr>
   					<odin:hidden property="aae203" />
   					<odin:textEdit property="aae203y" label="&nbsp&nbsp&nbsp&nbsp军龄折算年限" width="50" readonly="true" />
   					<odin:textEdit property="aae203m" label="&nbsp年" width="50" readonly="true" /><td style="font:12px">月</td>
   					</tr></table></td>
   				</tr>
   				<tr>
   					<odin:select property="eic024" label="军转干部" codeType="eic024" size="20" readonly="true"/>
   					<odin:select property="eic025" label="53年前入伍" codeType="eic025" size="20" readonly="true"/>
   					<odin:select property="eic036" codeType="eic036" size="20" label="53年前参加工作" readonly="true"/>	
   				</tr>
   				<tr>
					<td colspan="2"><table><tr>
					<odin:dateEdit property="aae030" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp征地时间" width="70" format="Ym" readonly="true"/>
					<odin:dateEdit property="aae031" label="&nbsp—" width="70" format="Ym" readonly="true"/>
					</tr></table></td>
	   				<odin:select property="eic019" label="缴费类型" codeType="AAZ289" size="20" readonly="true"/>
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="eic020"/>	
	   				<odin:textEdit property="eic020y" label="&nbsp&nbsp&nbsp&nbsp征地缴费年限" width="50" readonly="true"/>
	   				<odin:textEdit property="eic020m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
   				</tr>
   				<tr id="hide1" style="display: none;">
			   		<odin:select property="aac020" label="行政职务(级别)" codeType="AAC020" size="20" readonly="true"/> 	
   					<odin:select property="aac014" label="技术职称" size="20" codeType="AAC014"  readonly="true"/>
   					<odin:select property="aac015" label="技术等级" codeType="AAC015" size="20"  readonly="true" />
   				</tr>
   				<tr id="hide2" style="display: none;">
   				    <odin:select property="eic090" label="行政职务(级别)" codeType="EIC090" size="20" readonly="true"/>  
	     			<odin:select property="eic091" label="技术职称" codeType="EIC091" size="20" readonly="true"/>	     			
	     			<odin:select property="eic092" label="技术等级" codeType="EIC092"  size="20" readonly="true"/> 
	  			</tr>
	  			<tr>
	  				<odin:select property="eic073" label="机关工勤人员" codeType="EIC073" size="20" readonly="true" />
	  				<odin:select property="eic028" label="国企职教幼教" codeType="eic028" size="20" />
	  				<odin:select property="eic037" label="事改企人员" codeType="EIC037" size="18" value="0" />
	  			</tr>
			   	<tr>
			   	 	<odin:select property="aaa154" label="荣誉级别" codeType="aaa154" size="20" readonly="true" />
			   		<odin:dateEdit property="aac054" label="荣誉时间"  size="20" readonly="true"/>
	     			<odin:select property="eic081" codeType="eic081"  size="20" label="【221文件】人员类别" readonly="true"/>	
				</tr>
			   	<tr>    	   
			       	<odin:textEdit property="eic112" label="核定养老金" size="23" readonly="true"/>
					<odin:select property="aae116" codeType="aae116" label="待遇发放状态"  size="20"  readonly="true"/>
						<td colspan="2"><table><tr>
	   				<odin:hidden property="eic083"/>	
	   				<odin:textEdit property="eic083y" label="【221文件】补缴年限" width="50" readonly="true"/>
	   				<odin:textEdit property="eic083m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
			   	</tr>
			   	<tr> 
			   		<odin:textEdit property="aic165" label="个帐储存额" size="23" readonly="true"/>
			   	   	<odin:textEdit property="aic167" label="个帐个人部分比例" size="23" readonly="true"/> 
			   		<odin:textEdit property="aic164" label="平均缴费工资指数" size="23" readonly="true"/>			   	   	      
			   	    <td></td><td></td>	            
			   	</tr>
			   	<tr>		
			   		<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" size="20"  readonly="true"/>
			   		<odin:select property="eab030" label="所属社区" size="20"  codeType="EAB030"  readonly="true"/>
			   		<td colspan="2"><table><tr>
   					<odin:hidden property="eac304" />
   					<odin:textEdit property="eac304y" label="&nbsp&nbsp&nbsp&nbsp知青下乡年限" width="65" readonly="true"/>
   					<odin:textEdit property="eac304m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
   					</tr></table></td>
			   	</tr>	 
			   	<tr>
			   		<odin:select property="eic072" label="人员类别(企业)" codeType="EIC072" size="20"  readonly="true"/>	
			   		<odin:select property="eac152" label="人员类别(事业)" codeType="EAC152" size="20"  readonly="true"/>
			   		<td colspan="2" ><table><tr>
	   				<odin:hidden property="eic027"  />	
	   				<odin:textEdit property="eic027y" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp连续工龄" width="50" readonly="true"/>
	   				<odin:textEdit property="eic027m" label="&nbsp年" width="50" readonly="true" /><td style="font:12px">月</td>
	   				</tr></table></td> 
			   	</tr>
			   	<tr>
			        <odin:textEdit property="aae006" label="家庭地址" size="78" colspan="4" readonly="true"/>		
			        <odin:textEdit property="aae007" label="邮政编码" size="23" readonly="true"/>	   	 		   	 		
			   </tr>	
			   <tr> 
			    	<odin:select property="aae008" label="委托发放银行" codeType="aae008" size="20" readonly="true"/>     
			       	<odin:textEdit property="aae010" label="银行账号" size="73" colspan="4" readonly="true"/>
			   </tr>
			   <tr>
			   		<odin:select property="sfbd" label="是否绑定银行卡" data="['0','否'],['1','是']" onchange=""/>
			   		<odin:select property="tda002" label="是否享受市级军转补贴" codeType="TDA002"></odin:select>
			   </tr>
			   <tr>
			     <td colspan="6">
			       <table id="bdyhk" style="display:none">
			         <tr>
			   		  <odin:select property="aae008_k" label="绑定银行" codeType="aae008" colspan="2" size="20" readonly="true"/>
			   		  <odin:textEdit property="aae010_k" label="绑定银行账号" size="73" colspan="4" readonly="true"/>
			   		 </tr>
			       </table>	
			     </td>
			     <td></td>
			   </tr>
			   <tr> 
			       	<odin:textEdit property="eaz049" label="异地开户银行" colspan="4" size="78" readonly="true"/>	
			       	<odin:textEdit property="aae005" label="联系电话" size="23" readonly="true"/>       	
			   </tr>
			   <tr>		   
				    <odin:select property="eac115"  codeType="eac115" label="土征新增类型" size="20" filter="aaa102 in ('1','2')" readonly="true"/>  
		   	 		<odin:select property="eae035" codeType="eae035"  size="20" label="离休二费标志" readonly="true"/>
		   	 		<odin:select property="eic035" codeType="eic035"  size="20" label="工商业者身份" readonly="true"/>					   	
			   </tr>  	
			   <tr>
			   		<odin:select property="eic033"  codeType="eic033" label="市属事业单位离休" size="20"  readonly="true"/>  
			   		<odin:select property="eic034"  codeType="eic034" label="政调企退休人员" size="20"  readonly="true"/>  
			   		<td colspan="2"><table><tr>
	   				<odin:hidden property="eic097" />
	   				<odin:textEdit property="eic097y" label="&nbsp&nbsp10转15年年限" width="60" readonly="true"/>
	   				<odin:textEdit property="eic097m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>  
	   	 			<td></td><td></td>
	   	 			<td></td><td></td>
			   </tr>
			    <tr>
			   		<odin:textEdit property="aae013" colspan="4" size="78" label="备注" readonly="true"/>
			   		<odin:select property="eac310" label="是否延缴" codeType="eac310" size="20" readonly="true"/>	
			   </tr>
			   <tr height="100px">
			   		
			   </tr>
			</table>
		</odin:groupBox>
		<odin:hidden property="aac001"/>
   		<odin:hidden property="ekc002"/>
   		<odin:hidden property="aic166"/>
		<odin:hidden property="aae009"/>
  

   </odin:tabCont>
   <odin:tabCont itemIndex="tab2" className="">		
   		<Iframe id="frame2" width="100%" height="100%" scrolling="auto" frameborder="0"></Iframe>	
   </odin:tabCont>
   <odin:tabCont itemIndex="tab3" className="">
   		<Iframe id="frame3" width="100%" height="100%" scrolling="auto" frameborder="0" ></Iframe>	
   </odin:tabCont> 
      <odin:tabCont itemIndex="tab5" className="">
   		<Iframe id="frame5" width="100%" height="100%" scrolling="auto" frameborder="0" ></Iframe>	
   </odin:tabCont> 
   <odin:tabCont itemIndex="tab4" className="">
   		<Iframe id="frame4" src="BenefitItems.jsp" width="100%" height="100%" scrolling="auto" frameborder="0" ></Iframe>	
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab6" className="">
   		<Iframe id="frame6"  width="100%" height="100%" scrolling="auto" frameborder="0" ></Iframe>	
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab7" className="">
   		<Iframe id="frame7"  width="100%" height="100%" scrolling="auto" frameborder="0" ></Iframe>	
   </odin:tabCont> 
</odin:tab>
</div>
<script>
	Ext.onReady(function(){
		if(MDParam.param1 == "RTTRMT_CALC_CORP"){
			document.getElementById("hide1").style.display="";
		}
		
		if(MDParam.param1 == "RTTRMT_CALC_GOV"){
			document.getElementById("hide2").style.display="";
		}
	
		document.all.aac001.value='<%=request.getParameter("aac001")%>';
	    var aac001=document.all.aac001.value;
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

