function search(){
	var aac001=document.all.aac001.value;
	var aae001=document.all.shijian1.value;
	var date=new Date();
	var sql="select * from ic54 where aaz308 in (select b.aaz308 from ic03 b where 1=1";
	if(aac001){
		sql=sql+" and b.aac001="+aac001;
	}else{
		alert("请输入人员");
		return;
	}
	sql=sql+" )"
	if(aae001){
		if(isNaN(aae001)||aae001<1900||aae001>date.getFullYear()){
			alert("请输入正确的年份")
			return;
		}
		sql=sql+" and aae001="+ aae001;
	}
//	odin.alert(sql);
	odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
}
function clear(){
}
function save(){
	var gridItemStore=Ext.getCmp("grid").store;
	var saveData=new Array();
		var j=0;
		var rizhi="";
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
					if(k=="aae001"){		
						rizhi=rizhi+"aae001:"+gridItemStore.data.itemAt(i).data[k]+"年，";
					}
				}
				j++;
			}
			}
	if(saveData==""){
		alert("请选择要保存的项目");
		return;
			}
	var store = Ext.util.JSON.encode(saveData);
	document.all.ic54date.value=store;
	document.all.rizhi.value=rizhi;
	odin.submit(GuangLiDangAnForm,saveSucc,saveFild);
}
function saveSucc(){
	odin.alert("修改成功");
}
function saveFild(){
	alert("修改失败");
	odin.reset();
}
function getPersonInfo(recode){
	document.all.eac001.value=recode.eac001;
	document.all.aac001.value=recode.aac001;
	document.all.aac003.value=recode.aac003;
	document.all.aae135.value=recode.aae135;
}
function canzhao(){
	document.getElementById("div1").style.display="";
	document.getElementById("div3").style.display="";
}
function quxiao(){
	document.getElementById("div1").style.display="none";
	document.getElementById("div3").style.display="none";
}
function queding(){
	var aac001=document.all.aac001.value;
	var aae001=document.getElementById("t1").value;
	var date=new Date();
	var sql="select '' eac097,aaz308,aae041,aae042,eac003,aae180,eae026,eic004,'20151201'aae079,aaa027,aaa042,aaa041,eac021,eac022,eac023,eac024,eac027,eac028,'2015'aae001,aaz001,aaa043 from ic54 where aaz308 in (select b.aaz308 from ic03 b where 1=1";
	if(aac001){
		sql=sql+" and b.aac001="+aac001;
	}else{
		alert("请输入人员");
		return;
	}
	sql=sql+" )"
	if(aae001){
		if(isNaN(aae001)||aae001<1900||aae001>date.getFullYear()){
			alert("请输入正确的年份")
			return;
		}
		sql=sql+" and aae001="+ aae001;
	}
//	odin.alert(sql);
	odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
	document.getElementById("div1").style.display="none";
	document.getElementById("div3").style.display="none";
}

function startMove(obj,json,endFn){  
    clearInterval(obj.timer);  
    obj.timer = setInterval(function(){  
        var bBtn = true;  
        for(var attr in json){  
            var iCur = 0;  
            if(attr == 'opacity'){  
                if(Math.round(parseFloat(getStyle(obj,attr))*100)==0){  
                iCur = Math.round(parseFloat(getStyle(obj,attr))*100);  
                }  
                else{  
                    iCur = Math.round(parseFloat(getStyle(obj,attr))*100) || 100;  
                }     
            }  
            else{  
                iCur = parseInt(getStyle(obj,attr)) || 0;  
            }  
              
            var iSpeed = (json[attr] - iCur)/8;  
            iSpeed = iSpeed >0 ? Math.ceil(iSpeed) : Math.floor(iSpeed);  
            if(iCur!=json[attr]){  
                bBtn = false;  
            }  
            if(attr == 'opacity'){  
                obj.style.filter = 'alpha(opacity=' +(iCur + iSpeed)+ ')';  
                obj.style.opacity = (iCur + iSpeed)/100;  
            }  
            else{  
                obj.style[attr] = iCur + iSpeed + 'px';  
            }  
        }  
          
        if(bBtn){  
            clearInterval(obj.timer);  
            if(endFn){  
                endFn.call(obj);  
            }  
        }  
    },30);  
}  
function getStyle(obj,attr){  
    if(obj.currentStyle){  
        return obj.currentStyle[attr];  
    }  
    else{  
        return getComputedStyle(obj,false)[attr];  
    }  
}  
//运动对象，属性，持续时间，运动方式，回调函数  
function startMove2(obj, attrs, duration, fx, callback) {  
    clearInterval(obj.timer);  
    var startTime = new Date();  
    var j = {};  
    for (var attr in attrs) {  
        j[attr] = {};  
        //计算初始值  
        if (attr == 'opacity') {  
            j[attr].b = Math.round(getStyle(obj, attr) * 100);  
        } else {  
            j[attr].b = parseInt(getStyle(obj, attr));  
        }  
        //计算初始值与目标值的差值  
        j[attr].c = attrs[attr] - j[attr].b;  
    }  
    var d = duration;  
    obj.timer = setInterval(function() {  
        var t = new Date() - startTime;  
        //当第一进入方法的时间与当前时间差值大于动画的执行时间，停止定时器。  
        if (t >= d) {  
            t = d;  
            clearInterval(obj.timer);  
        }  
        for (var attr in attrs) {  
            var curValue = Tween[fx](t, j[attr].b, j[attr].c, d);  
            if (attr == 'opacity') {  
                obj.style.opacity = curValue / 100;  
                obj.style.filter = 'alpha(opacity=' + curValue + ')';  
            } else {  
                obj.style[attr] = curValue + 'px';  
            }  
        }  
        if (t == d) {  
            callback && callback();  
        }  
    }, 15);  
}  
function getStyle2(obj, attr) {  
    if (obj.currentStyle) {  
        return obj.currentStyle[attr];  
    } else {  
        return getComputedStyle(obj, false)[attr];  
    }  
}  

