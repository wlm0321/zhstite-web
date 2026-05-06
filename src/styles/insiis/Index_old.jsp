<%@ page language="java" contentType="text/html; charset=GB18030"
	pageEncoding="GB18030" import="com.lbs.commons.GlobalNames"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<HTML>
<HEAD>
<TITLE>浙大网新社会保险信息管理系统</TITLE>
<META HTTP-EQUIV="Content-Type" CONTENT="text/html;charset=gb2312">
<link rel="stylesheet" type="text/css" href="basejs/ext/resources/css/ext-all.css" />
<script type="text/javascript" src="basejs/ext/adapter/ext/ext-base.js"></script>
<script type="text/javascript" src="basejs/ext/ext-all.js"></script>
<style type="text/css">
<!--
.leftnavbar {
	height: 573px;
	width: 197px;
	float: left;
	overflow:visible;
	visibility:visible;
}
.splitter {
	height: 573px;
	width: 7px;
	float: left;
	cursor: hand;
	position:relative;
}
.bizarea {
	height: 573px;
	float:left;
	position:absolute;
	width: 770px;
	margin-right:0px;
	margin-left:0px;
	overflow:hidden;
}
.vtd {
	overflow: hidden;
}
.mainmenu {
	background-image: url(img/main_leftnav_2.jpg);
	width: 197;
	height:410;
	overflow:hidden;
}
-->
</style>
</HEAD>
<odin:treemenu/>
<script language="javascript" >
var tabs;
Ext.ux.TabCloseMenu = function(){
    var tabs, menu, ctxItem;
    this.init = function(tp){
        tabs = tp;
        tabs.on('contextmenu', onContextMenu);
    }

    function onContextMenu(ts, item, e){
        if(!menu){ // create context menu on first right click
            menu = new Ext.menu.Menu([{
                id: tabs.id + '-close',
                text: '关闭本页',
                handler : function(){
                    tabs.remove(ctxItem);
                }
            },{
                id: tabs.id + '-close-others',
                text: '关闭其他页',
                handler : function(){
                    tabs.items.each(function(item){
                        if(item.closable && item != ctxItem){
                            tabs.remove(item);
                        }
                    });
                }
            }]);
        }
        ctxItem = item;
        var items = menu.items;
        items.get(tabs.id + '-close').setDisabled(!item.closable);
        var disableOthers = true;
        tabs.items.each(function(){
            if(this != item && this.closable){
                disableOthers = false;
                return false;
            }
        });
        items.get(tabs.id + '-close-others').setDisabled(disableOthers);
        menu.showAt(e.getPoint());
    }
};

  function addTab(atitle,aid,src){
      var tab=tabs.getItem(aid);
      if (tab){
        tabs.activate(tab);
      }else{
	      tabs.add({
	          title: (atitle),
	          id: aid,
	          iconCls: 'tabs',
	          html: '<Iframe width="100%" height="100%" scrolling="auto" frameborder="0" src="'+src+'" style="clear:both;margin-left:0px;margin-right:0px;float:right;"></Iframe>',
	          closable:true
	      }).show();
	    }
  };

Ext.onReady(function(){
	//showMenuTree();
	tree.render();
	/*
	//Create Trees
	var tree = new Ext.tree.TreePanel({
		el:'mainmenu',
		animate:true,
		autoScroll:true,
		enableDD:false,
		containerScroll: true,
		loader: new Ext.tree.TreeLoader({dataUrl:'menutree.html'})
	});

	var root = new Ext.tree.TreeNode({
		text: '功能菜单',
		draggable:false, // disable root node dragging
		id:'source'
	});
	tree.setRootNode(root);

	var websitenode = new Ext.tree.TreeNode({
	  text: '常用网站',
	  draggable:false,
	  id:'websiteroot'
	});
	root.appendChild(websitenode);


	node1=websitenode.appendChild(new Ext.tree.TreeNode({
	  text: 'Microsoft',
	  draggable:false,
	  id:'web_microsoft',
	  leaf:true,
	  href:'javascript:alert(\'Microsoft\')'
	}));

	node1.on('click',function(){
        alert("You clicked the button")});

	node1.on('click',function(){
        alert("You clicked the button2")});

	tree.render();
	*/
	//Create TabPanel and Tabs
	tabs = new Ext.TabPanel({
        renderTo:'bizarea',
        resizeTabs:true, // turn on tab resizing
        minTabWidth: 135,
        tabWidth:135,
        enableTabScroll:true,
        width:"100%",
        height:573,
        defaults: {autoScroll:false,autoWidth:true},
        plugins: new Ext.ux.TabCloseMenu()
    });

});


function switchNav(){
  var nav=document.getElementById("leftnav");
  var splitter=document.getElementById("splitter");
  var bizarea=document.getElementById("bizarea");
  var content=document.getElementById("content");
  var style=nav.style;
  //alert(style.visibility);
  if (style.visibility=="" || style.visibility=="visible"){
    style.visibility="hidden";
	splitter.style.left=-197;;
	bizarea.style.left=29;
	bizarea.style.width=967;
	tabs.doLayout();
  }
  else
  {
    style.visibility="visible";
	splitter.style.left=0;
	bizarea.style.width=770;
	bizarea.style.left=29+197;
	tabs.doLayout();
  }
};

function loadPage(treenode, url){
	addTab(treenode.text,treenode.id,'<%=request.getContextPath()%>'+url);
};

/*
function showMenuTree()
{
    var tree = new Ext.tree.TreePanel({	el:'mainmenu',animate:true,autoScroll:true,	enableDD:false,	containerScroll: true});
	var menuroot = new Ext.tree.TreeNode({text: '功能菜单',draggable:false, id:'menuroot'});
	tree.setRootNode(menuroot);

	var n2=menuroot.appendChild(new Ext.tree.TreeNode({text:'公共业务子系统',draggable:false,id:'402880a913b2f9da0113b2feab8a000c',leaf:false}));
	var n20=n2.appendChild(new Ext.tree.TreeNode({text:'单位信息管理',draggable:false,id:'402880a913b2f9da0113b2ff034f000d',leaf:false}));
	var n22=n20.appendChild(new Ext.tree.TreeNode({text:'单位信息登记',draggable:false,id:'4028809113b407420113b40e62410008',href:'javascript:alert(\'/commonbusiness/corpinfo/corpregister/CorpRegisterAction.do?method=add\')',leaf:true}))
	;var n66=n20.appendChild(new Ext.tree.TreeNode({text:'单位信息维护',draggable:false,id:'4028809113b407420113b41bcff0000f',href:'javascript:alert(\'/commonbusiness/corpinfo/corpmodify/CorpModifyAction.do?method=modify\')',leaf:true}));
	var n131=n20.appendChild(new Ext.tree.TreeNode({text:'单位信息注销',draggable:false,id:'4028809113be7ffe0113be8154150006',href:'javascript:alert(\'/commonbusiness/corpinfo/corplogout/CorpLogoutAction.do?method=save\')',leaf:true}));
	var n21=n2.appendChild(new Ext.tree.TreeNode({text:'demo',draggable:false,id:'4028cf6e16379cc4011637ba487d000c',href:'javascript:alert(\'/commonbusiness/demo/demoAction.do\')',leaf:true}));
	var n65=n2.appendChild(new Ext.tree.TreeNode({text:'单位参保关系管理',draggable:false,id:'4028809113bea4c10113bea690300003',leaf:false}));
	var n18=n65.appendChild(new Ext.tree.TreeNode({text:'单位新参保',draggable:false,id:'4028809113bea4c10113bea874ed0004',href:'javascript:alert(\'/commonbusiness/corpinsure/corpjoin/CorpJoinAction.do?method=save\')',leaf:true}));
	tree.render();
	};
*/

</script>



<BODY BGCOLOR=#FFFFFF LEFTMARGIN=0 TOPMARGIN=0 MARGINWIDTH=0 MARGINHEIGHT=0>
<!-- ImageReady Slices (main709_2.psd) -->
<TABLE ID="__01" WIDTH=1014 HEIGHT=709 BORDER=0 CELLPADDING=0 CELLSPACING=0 align="center">
	<TR>
		<TD>
			<TABLE ID="__05" WIDTH=1014 HEIGHT=73 BORDER=0 CELLPADDING=0 CELLSPACING=0>
				<TR>
					<TD>
						<IMG SRC="img/main_top.jpg" WIDTH=1014 HEIGHT=73 ALT=""></TD>
				</TR>
			</TABLE></TD>
	</TR>
	<TR>
		<TD>
			<TABLE ID="__04" WIDTH=1014 HEIGHT=573 BORDER=0 CELLPADDING=0 CELLSPACING=0>
				<TR>
					<TD>
						<IMG SRC="img/main_mid_1.jpg" WIDTH=21 HEIGHT=573 ALT=""></TD>
					<TD>
						<TABLE WIDTH=974 HEIGHT=573 BORDER=0 CELLPADDING=0 CELLSPACING=0 BACKGROUND="img/main_mid_2.jpg">
							<TR>
								<TD id="td1" class="vtd">
									<!--Left Navigation Bar-->
									<DIV style="width:100%">
									<DIV align="left" class="leftnavbar" id="leftnav">
										<TABLE ID="__leftnav" WIDTH=197 HEIGHT=573 BORDER=0 CELLPADDING=0 CELLSPACING=0 style="overflow:hidden">
											<TR>
												<TD>
													<IMG SRC="img/main_leftnav_1.jpg" WIDTH=197 HEIGHT=27 ALT=""></TD>
											</TR>
											<TR>
												<TD>
													<DIV id="mainmenu" class="mainmenu">

													</DIV>
													<!--
													<IMG SRC="img/main_leftnav_2.jpg" WIDTH=197 HEIGHT=414 ALT=""></TD>
													-->
											</TR>
											<TR>
												<TD>
													<IMG SRC="img/main_leftnav_3.jpg" WIDTH=197 HEIGHT=29 ALT=""></TD>
											</TR>
											<TR>
												<TD>
													<IMG SRC="img/main_leftnav_4.jpg" WIDTH=197 HEIGHT=80 ALT=""></TD>
											</TR>
											<TR>
												<TD>
													<IMG SRC="img/main_leftnav_5.jpg" WIDTH=197 HEIGHT=23 ALT=""></TD>
											</TR>
										</TABLE>
								  </DIV>
								  <DIV align="left" id="splitter" class="splitter" onClick="javascript:switchNav()">
								    <TABLE ID="__spilitter" WIDTH=7 HEIGHT=573 BORDER=0 CELLPADDING=0 CELLSPACING=0>
										<TR>
											<TD>
												<IMG SRC="img/main_spilitter.jpg" WIDTH=7 HEIGHT=573 ALT="" ></TD>
										</TR>
									</TABLE>
								  </DIV>
								  <div id="bizarea" class="bizarea">
									<!--
									<iframe id="content" height="573" width="100%" scrolling="auto" frameborder="0" src="http://www.163.com" allowtransparency="yes">
									</iframe>
									-->
								  </div>
								  </DIV>
								  </TD>
							</TR>
						</TABLE></TD>
						<!--
						<IMG SRC="img/main_mid_2.jpg" WIDTH=974 HEIGHT=573 ALT=""></TD>
						-->
					<TD>
						<IMG SRC="img/main_mid_3.jpg" WIDTH=19 HEIGHT=573 ALT=""></TD>
				</TR>
			</TABLE></TD>
	</TR>
	<TR>
		<TD>
			<TABLE ID="__03" WIDTH=1014 HEIGHT=26 BORDER=0 CELLPADDING=0 CELLSPACING=0>
				<TR>
					<TD>
						<IMG SRC="img/main_stat_1.jpg" WIDTH=21 HEIGHT=26 ALT=""></TD>
					<TD>
						<IMG SRC="img/main_stat_2.jpg" WIDTH=29 HEIGHT=26 ALT=""></TD>
					<TD>
						<TABLE WIDTH=945 HEIGHT=26 BORDER=0 CELLPADDING=0 CELLSPACING=0 BACKGROUND="img/main_stat_3.jpg">
							<TR>
								<TD>
									<font size="2" id="welcometext">&nbsp;欢迎登录</font>
								</TD>
							</TR>
						</TABLE>
						<!--
						<IMG SRC="img/main_stat_3.jpg" WIDTH=945 HEIGHT=26 ALT=""></TD>
						-->
					<TD>
						<IMG SRC="img/main_stat_4.jpg" WIDTH=19 HEIGHT=26 ALT=""></TD>
				</TR>
			</TABLE></TD>
	</TR>
	<TR>
		<TD>
			<TABLE ID="__02" WIDTH=1014 HEIGHT=37 BORDER=0 CELLPADDING=0 CELLSPACING=0>
				<TR>
					<TD>
						<IMG SRC="img/main_bottom.jpg" WIDTH=1014 HEIGHT=37 ALT=""></TD>
				</TR>
			</TABLE></TD>
	</TR>
</TABLE>
<!-- End ImageReady Slices -->
</BODY>
</HTML>

