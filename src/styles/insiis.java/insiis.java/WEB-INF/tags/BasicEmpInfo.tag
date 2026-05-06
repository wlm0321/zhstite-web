<%@ tag pageEncoding="GBK" body-content="empty" small-icon=""
 display-name="人员基础信息" description="人员基础信息" %>
<%@ attribute name="onPersonSelected" description="当人员被选择时调用" required="false"%>
<%@ attribute name="onPersonCleared" description="当人员被清除时调用" required="false"%>
<%@ attribute name="beforeDetailsCollapse" description="人员详细信息面板收缩前触发的事件" required="false"%> 
 <%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<% 
String ctxpathemp = request.getContextPath();
%>
<style type="text/css">
	    .listname {
		font-family: "微软雅黑", "黑体", "宋体";
		font-size: 14px;
		font-weight: bold;
	}
	    .listsex {
		font-family: "宋体";
		font-size: 12px;
	}
	    .listtitle {
		font-family: "黑体", "宋体";
		font-size: 13px;
	}
	    .listnormal {
		font-family: "宋体";
		font-size: 12px;
		text-decoration: none;
	}
		psinfo{
			background:transparent;
		}
	    .psinfo_name {
		font-family: "微软雅黑", "黑体", "宋体";
		font-size: 16px;
		font-weight: bold;
		color: #333333;
	}
	    .psinfo_title {
		font-family: "宋体";
		color: #000000;
		width: 60px;
		font-weight: 400;
		font-size: 13px;
	}
	.psinfo_brief {
		font-family: "宋体";
		margin-left: 3px;
		margin-right: 15px;
		color: #000000;
		font-size: 12px;
		font-weight:thin;
	}
	    .psinfo_data {
		font-family: "宋体";
		margin-left: 5px;
		margin-right: 15px;
		color: #333333;
		font-size: 12px;
	}
	.search-item {
	    font:normal 11px tahoma, arial, helvetica, sans-serif;
	    padding:3px 10px 3px 10px;
	    border:1px solid #fff;
	    border-bottom:1px solid #eeeeee;
	    white-space:normal;
	    color:#555;
	}
	.search-item h3 {
	    display:block;
	    font:inherit;
	    font-weight:bold;
	    color:#222;
	}
	
	.search-item h3 span {
	    float: right;
	    font-weight:normal;
	    margin:0 0 5px 5px;
	    width:100px;
	    display:block;
	    clear:none;
	}
	</style>
<div id="toolBarDiv"></div>
<script>
var yongduka="0";
function doReadCard(){
  var cardno;
  cardno = document.all('ocxObj').ReadICData(1,15,1);
  if (cardno !=null) 
    if (cardno.length != 19)
      alert(cardno);
    else{
		//intelligentSearch_clear();
		intelligentSearch_collapseDetails();
		setTimeout(function(){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByCardIdAction.do?method=getPersonByCardId',
			                   {'cardId':cardno},
			                   intelligentSearch_setPersonDetails,
			                   null);
			      },200);    
    }
}

var card="";

function doReadSbCard1(){
ICCInterCtl.IC_ReadCardInfo();
   var 	Status  = ICCInterCtl.Status;
   if(Status!=0){
  if(Status=='-200001'){ alert("打开端口错误"); return; }                            
  if(Status=='-200002'){ alert("关闭端口错误");  return; }                           
  if(Status=='-200013'){ alert("CPU卡复位错误"); return;  }                          
  if(Status=='-200014'){ alert("CPU卡通讯错误");  return; }                          
  if(Status=='-200023'){ alert("CPU卡片尚未插入"); return;  }                        
  if(Status=='-200024'){ alert("CPU卡片尚未取出"); return;  }                        
  if(Status=='-200025'){ alert("CPU卡片无应答"); return;  }                          
  if(Status=='-200026'){ alert("CPU卡不支持该命令"); return;  }                      
  if(Status=='-200027'){ alert("CPU卡命令长度错误"); return;  }                      
  if(Status=='-200028'){ alert("CPU卡命令参数错误"); return;  }                      
  if(Status=='-200029'){ alert("CPU卡访问权限不满足"); return;  }                    
  if(Status=='-200030'){ alert("CPU卡信息校验和出错 "); return;  }                   
  if(Status=='-200060'){ alert("密码键盘输入错误");return;   }                       
  if(Status=='-200061'){ alert("密码键盘输入超时");  return; }                       
  if(Status=='-200062'){ alert("密码键盘输入取消");  return; }                       
  if(Status=='-200069'){ alert("个人密码认证失败，只允许一次出错机会"); return;  }   
  if(Status=='-200070'){ alert("个人密码认证失败，只允许两次出错机会"); return;  }   
  if(Status=='-200071'){ alert("个人密码认证失败，只允许三次出错机会"); return;  }   
  if(Status=='-200072'){ alert("个人密码认证失败，只允许四次出错机会"); return;  }   
  if(Status=='-200073'){ alert("个人密码认证失败，只允许五次出错机会"); return;  }   
  if(Status=='-200074'){ alert("个人密码已经锁定"); return;  }                       
  if(Status=='-200075'){ alert("输入密码长度错误"); return;  }                       
  if(Status=='-200076'){ alert("社保PSAM卡复位错误");  return; }                     
  if(Status=='-200077'){ alert("内部认证错误");  return; }                           
  if(Status=='-200078'){ alert("外部认证错误"); return;  }                           
  if(Status=='-200100'){ alert("动态库加载错误"); return;  }                         
                                                                                     
                                                                                     
     alert("请放入磁卡");
     return;
   
   }
	var Outdata  = ICCInterCtl.OutData;
 	var cardleixing ;
 var cardid;

   var ll =Outdata.split("~");
 
   if(ll[0]==0){//老卡
  cardleixing=ll[2];
  //alert(cardleixing);
   }
    if(ll[0]==1){//新卡
   
   cardleixing=ll[1];
  //  alert(cardleixing);
   }
   yongduka='1';
  // alert(cardleixing);
intelligentSearch_collapseDetails();
		setTimeout(function(){
			odin.Ajax.request(contextPath+"/com/insigma/siis/local/module/common/search/GetPersonByCardIdAction.do?method=getPersonByCardId&cardId="+cardleixing+"",null,
			                
			                   intelligentSearch_setPersonDetails,
			                   null);
			      },200);    
}


function doReadSbCard2(){
ICCInterSBCtl.IC_ReadCardInfo();
   var 	Status  = ICCInterSBCtl.Status;
   if(Status!=0){
  if(Status=='-200001'){ alert("打开端口错误"); return; }                            
  if(Status=='-200002'){ alert("关闭端口错误");  return; }                           
  if(Status=='-200013'){ alert("CPU卡复位错误"); return;  }                          
  if(Status=='-200014'){ alert("CPU卡通讯错误");  return; }                          
  if(Status=='-200023'){ alert("CPU卡片尚未插入"); return;  }                        
  if(Status=='-200024'){ alert("CPU卡片尚未取出"); return;  }                        
  if(Status=='-200025'){ alert("CPU卡片无应答"); return;  }                          
  if(Status=='-200026'){ alert("CPU卡不支持该命令"); return;  }                      
  if(Status=='-200027'){ alert("CPU卡命令长度错误"); return;  }                      
  if(Status=='-200028'){ alert("CPU卡命令参数错误"); return;  }                      
  if(Status=='-200029'){ alert("CPU卡访问权限不满足"); return;  }                    
  if(Status=='-200030'){ alert("CPU卡信息校验和出错 "); return;  }                   
  if(Status=='-200060'){ alert("密码键盘输入错误");return;   }                       
  if(Status=='-200061'){ alert("密码键盘输入超时");  return; }                       
  if(Status=='-200062'){ alert("密码键盘输入取消");  return; }                       
  if(Status=='-200069'){ alert("个人密码认证失败，只允许一次出错机会"); return;  }   
  if(Status=='-200070'){ alert("个人密码认证失败，只允许两次出错机会"); return;  }   
  if(Status=='-200071'){ alert("个人密码认证失败，只允许三次出错机会"); return;  }   
  if(Status=='-200072'){ alert("个人密码认证失败，只允许四次出错机会"); return;  }   
  if(Status=='-200073'){ alert("个人密码认证失败，只允许五次出错机会"); return;  }   
  if(Status=='-200074'){ alert("个人密码已经锁定"); return;  }                       
  if(Status=='-200075'){ alert("输入密码长度错误"); return;  }                       
  if(Status=='-200076'){ alert("社保PSAM卡复位错误");  return; }                     
  if(Status=='-200077'){ alert("内部认证错误");  return; }                           
  if(Status=='-200078'){ alert("外部认证错误"); return;  }                           
  if(Status=='-200100'){ alert("动态库加载错误"); return;  }                         
                                                                                     
                                                                                     
     alert("请放入磁卡");
     return;
   
   }
	var Outdata  = ICCInterSBCtl.OutData;
 	var cardleixing ;
 var cardid;

   var ll =Outdata.split("~");
 
   if(ll[0]==0){//老卡
  cardleixing=ll[2];
  //alert(cardleixing);
   }
    if(ll[0]==1){//新卡
   
   cardleixing=ll[1];
  //  alert(cardleixing);
   }
   yongduka='1';
  // alert(cardleixing);
intelligentSearch_collapseDetails();
		setTimeout(function(){
			odin.Ajax.request(contextPath+"/com/insigma/siis/local/module/common/search/GetPersonByCardIdAction.do?method=getPersonByCardId&cardId="+cardleixing+"",null,
			                
			                   intelligentSearch_setPersonDetails,
			                   null);
			      },200);    
}



function doReadSbCard(){
 
	ICCInterCtl.IC_ReadCardInfo();
	var Status  = ICCInterCtl.Status;
	var Outdata  = ICCInterCtl.OutData;
  	var ErrMsg
  	var passWord="123456";
  
  	var port=document.all('TecsunOcx').Ts_iOpenPort();
  	if(port!=0){//打开读写器“0” 成功，其他不成功
    	ErrMsg=document.all('TecsunOcx').ErrMsg;
    	document.all('TecsunOcx').Ts_iClosePort();
    	odin.alert(ErrMsg);
   
    	return false;
	}
  	var flag;
  	flag=document.all('TecsunOcx').Ts_iReadCardNo(passWord);

  //密码不是初始密码123456
    
	if(flag!=0){
	   	if(flag==500){//未插卡
	    	alert(document.all('TecsunOcx').ErrMsg);
			document.all('TecsunOcx').Ts_iClosePort();
			return false;
		}
		var rs=window.showModalDialog("/insiis/pages/cardmgmt/cardpswmgmt/enterPassWord.jsp",null,"help:no;status:no;dialogWidth:30;dialogHeight:10");
			if(rs == null){//单击关闭
	       // document.all('TecsunOcx').Ts_iClosePort();
			return false;
		}
		if(rs!="1" ){//单击确定按钮
			passWord=rs;
			flag=document.all('TecsunOcx').Ts_iReadCardNo(passWord);
			if(flag!=0){
				ErrMsg=document.all('TecsunOcx').ErrMsg;
				document.all('TecsunOcx').Ts_iClosePort();
				odin.alert("输入密码不对，请校验！");
				return false;
			}
		}else{//单击重置按钮
			odin.alert("重置成功！");
			return false;
		}
	}
  
	var ReadCardMsg=document.all('TecsunOcx').ReadCardMsg;
  
  
  
	var closep=document.all('TecsunOcx').Ts_iClosePort();
  
	if(closep!=0){
		ErrMsg=document.all('TecsunOcx').ErrMsg;
		odin.alert(ErrMsg);
		return false;
	}
   
	card=""+ReadCardMsg;
	intelligentSearch_collapseDetails();
	setTimeout(function(){
		odin.Ajax.request(contextPath+"/com/insigma/siis/local/module/common/search/GetPersonByCardIdAction.do?method=getPersonByCardId&cardId="+card+"",null,
			intelligentSearch_setPersonDetails,null);},200);
}

function doChangePassWord(){
   //var cardid='C001001D1';
   var win = window.open("/insiis/pages/cardmgmt/cardpswmgmt/changePassWord.jsp?cardid="+card+"",'修改密码','status=no,toolbar=no,height=200,width=420');
    win.focus();

}

function intelligentSearch_collapseDetails(){
  <% if (beforeDetailsCollapse!=null && !beforeDetailsCollapse.equals("")){ %>
    <%=beforeDetailsCollapse%>();
  <%}%>
  Ext.getCmp('intelligentSearchPersonDetailsPanel').collapse(true);
}

function intelligentSearch_setPersonDetails(response){

	var panel = Ext.getCmp('intelligentSearchPersonDetailsPanel');
	intelligentSearchPersonDetailsTpl.overwrite(panel.body,response.data);
	setTimeout(function(){Ext.getCmp('intelligentSearchPersonDetailsPanel').expand(true);},200);
	displayPhoto(response.data.aac001);
	<%if(onPersonSelected!=null&&!onPersonSelected.equals("")){%>
	<%=onPersonSelected%>(response.data);
	response.data.yongduka=yongduka;
	<%}%>
	
}

function intelligentSearch_clear(b, pressed){
yongduka='0';
	Ext.getCmp('intelligentSearchBox').clearValue();
	intelligentSearch_collapseDetails();
	<%if(onPersonCleared!=null&&!onPersonCleared.equals("")){%>
	<%=onPersonCleared%>();
	<%}else{%>
	odin.reset();
	<%}%>
}

function advanceSerach(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openEmpInfoCommonQueryAction.do",null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	if(rs){
		odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
		                   {'personId':rs.aac001},
		                   intelligentSearch_setPersonDetails,
		                   null);
	}
}

<odin:gridJsonDataModel  id="aac001" root="candidates" totalProperty="count">
  <odin:gridDataCol name="aac001"/>
  <odin:gridDataCol name="eac001"/>
  <odin:gridDataCol name="aae135"/>
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aac004"/>
  <odin:gridDataCol name="aac006" isLast="true"/>
</odin:gridJsonDataModel>
<odin:dataStore name="intelligentSearchDataStore" url="/com/insigma/siis/local/module/common/search/SearchPersonAction.do?method=searchPerson">
</odin:dataStore>
<odin:template name="intelligentSearchCandidateTpl">
	'<tpl for="."><div class="search-item" style="width=400px">',
	'<p><span class="listname">{aac003}</span>,<span class="listsex">{aac004}</span>,&nbsp;{eac001},{aae135},',
	'<span class="listnormal">{aac006}</span></p>',
	'</div></tpl>'
</odin:template> 
<odin:template name="intelligentSearchPersonDetailsTpl">
    '<table>',
    '<tr><td valign="top">',
	'<div style="float:left;clear:both;margin-left:3px;"><div><p><span class="psinfo_name"><span id="t_aac003">{aac003}</span></span><span class="psinfo_brief">&nbsp;<span id="t_aac004">{aac004Name}</span>,社保编码&nbsp;<span id="t_eac001">{eac001}</span>,&nbsp;<span id="t_aaa029">{aaa029Name}</span>&nbsp;<span id="t_aae135">{aae135}</span>,',
	'&nbsp;&nbsp;<span id="t_aac006">{aac006s}</span>&nbsp;出生,&nbsp;<span id="t_aac007">{aac007s}</span>&nbsp;参加工作,&nbsp;<span id="t_aac012">个人身份&nbsp;{aac012Name}</span>,<span>',
	'&nbsp;在保险种&nbsp;[',
	'<tpl for="insurances">',
	'&nbsp;{aae140_value}',
	'</tpl>',
	'&nbsp;]',
	'&nbsp;</span><span id="link"><a href=javascript:loadPersonPage("{aac001}");>详细信息</a></span>',
	'</span></div>',
	'<div style="margin-top:3px">',
	'<span class="psinfo_title">参保单位:</span>',
	'<span class="psinfo_data">',
	'<tpl for="corps">',
	'<a href=javascript:loadOrgPage("{aab001}");>{aab004}</a>&nbsp;',
	'</tpl>',
	'</span>',
	'</div>',
	'</div>',
	'</td>',
	'<td width="57">',
	'<img  id="czrkxp"  width="57" alt="无照片"  onmouseover="onPhoto(this)" onmouseout="outPhoto(this)" height="70"/>',
	'</td></tr>',
	'</table>',
	{
     hasInsurances: function(insurances){
         return insurances[0] != null;
     }
	}
</odin:template>
////////////////调用单位综合查询///////////////////////////////
function loadOrgPage(aab001){
  	var tabs=top.main.tabs;
	var aid="737cbc96cc4e0051161145b2bf0b6fa5";  	   
	var tab=tabs.getItem(aid);
	if (tab){tabs.remove(tab);}
    odin.loadPageInTab("737cbc96cc4e0051161145b2bf0b6fa5","/pages/organizationmgmt/archivequery/OpenArchiveQueryAction.do?orgid="+aab001+"",false,"");
}
function onPhoto(btn){
btn.width = "200";
btn.height = "240";
}
function outPhoto(btn){
btn.width = "50";
btn.height = "70";
}
/////////////////调用人员综合查询///////////////////////////////////////
function loadPersonPage(aac001){
    var tabs=top.main.tabs;
    var aid="4028c7be16f518780116f51fe87f0006";  	   
  	var tab=tabs.getItem(aid);
  	if (tab){tabs.remove(tab);}
    odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+aac001+"",false,"");
}
function displayPhoto(aac001){
  document.all.czrkxp.src=contextPath+"/com/insigma/siis/local/module/common/search/PhotoSearchAction.do?method=findPersonPhotoInfo&&aac001="+aac001;
}
</script>
<!-- ocx控件已不用了 -->
 <object id="ocxObj" style="display:none" classid="CLSID:A00B372D-2E58-4874-B9CD-2BDC179FD821" 
 codebase="<%=ctxpathemp %>/ICCInter.ocx">
 </object>
 <OBJECT ID="TecsunOcx" style="display:none"
   CLASSID="CLSID:D49BD385-AA5B-4DA3-9903-10CEDBCA3151"
   CODEBASE="<%=ctxpathemp %>/TecsunOcx.ocx">
</OBJECT>
<OBJECT	id=ICCInterCtl style="display:none" align="CENTER" WIDTH=0 HEIGHT=0	codeBase=ICCInterActiveX.CAB#version=1,0,0,1 classid=CLSID:E1A18D2F-3C3A-496B-8A7C-2FF96AD67066></OBJECT>
<OBJECT	id=ICCInterSBCtl style="display:none" align="CENTER" WIDTH=0 HEIGHT=0 codeBase=ICCInterSBActiveX.CAB#version=1,0,0,2 classid=CLSID:14150702-7BDC-4589-A1AA-1150D77B3C7B></OBJECT>
<odin:panel property="intelligentSearchPersonDetailsPanel" frame="false" collapsed="true"  collapsible="true" contentEl=""/>                      
<odin:toolBar property="intelligentSearchBar" applyTo="toolBarDiv">
  <odin:textForToolBar text="<img src=/insiis/img/icon/ry_serach.gif >人员搜索:"></odin:textForToolBar>
  <odin:comboxForToolBar width="350" tpl="intelligentSearchCandidateTpl" displayField="aac003" property="intelligentSearchBox" store="intelligentSearchDataStore" minChars="2" onSelect="
  function(record){ 
					var aac001 = record.data.aac001;
					
					Ext.getCmp('intelligentSearchBox').collapse();
					//intelligentSearch_clear();					
					Ext.getCmp('intelligentSearchBox').clearValue();
					intelligentSearch_collapseDetails();
					setTimeout(function(){odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
					                   {'personId':aac001},
					                   intelligentSearch_setPersonDetails,
					                   null);},200);
					  }
  "></odin:comboxForToolBar>
 <odin:separator></odin:separator>
 <odin:textForToolBar text="<a href=javascript:advanceSerach();>高级</a>"></odin:textForToolBar>
  <odin:fill></odin:fill>                                                
  <odin:buttonForToolBar  text="清空"  handler="intelligentSearch_clear" icon="/insiis/img/icon/qinkong.gif" cls="x-btn-text-icon"></odin:buttonForToolBar>
 
 
  <odin:separator />
  <odin:buttonForToolBar  text="读社保卡(新)" handler="doReadSbCard2" icon="/insiis/img/icon/duka.gif" cls="x-btn-text-icon"></odin:buttonForToolBar>
  
  <odin:buttonForToolBar  text="读社保卡" isLast="true" handler="doReadSbCard1" icon="/insiis/img/icon/duka.gif" cls="x-btn-text-icon"></odin:buttonForToolBar>
  
</odin:toolBar>



